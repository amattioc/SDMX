% Copyright 2010,2014 Bank Of Italy
%
% Licensed under the EUPL, Version 1.1 or - as soon they
% will be approved by the European Commission - subsequent
% versions of the EUPL (the "Licence");
% You may not use this work except in compliance with the
% Licence.
% You may obtain a copy of the Licence at:
%
%
% http://ec.europa.eu/idabc/eupl
%
% Unless required by applicable law or agreed to in
% writing, software distributed under the Licence is
% distributed on an "AS IS" basis,
% WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either
% express or implied.
% See the Licence for the specific language governing
% permissions and limitations under the Licence.
%

function initSDMX 
    %initSDMX Configure the Java environment for the SDMX toolbox.
    %
    %   initSDMX() adds the bundled SDMX Java archive to MATLAB
    %   dynamic Java class path when it is not already present.

    persistent isInitialized
    if ~isempty(isInitialized) && isInitialized
        return;
    end
    
    % Get location of JAR file
    d = dir(fullfile(fileparts(fileparts(mfilename('fullpath'))), 'lib', 'SDMX-*.jar'));
    jarPath = fullfile(d.folder, d.name);
    
    if ~isfile(jarPath)
        error('sdmx:setupEnv:missingJar', 'The JAR file is missing, please reinstall the toolbox');
    end
    
    isOnline = matlab.internal.environment.context.isMATLABOnline;
    if isOnline
        env = jenv;
        if env.Status == "loaded"
            if ~startsWith(env.Version, 'openjdk version "11')
                error('sdmx:setupEnv:javaAlreadyLoaded', 'Java %s was already loaded - restart MATLAB Online and try again.', env.Version);
            end
        else
            localJre    = "/tmp/jre-11";
            cacheTar    = fullfile(userpath, "jre-11.tar.gz");
            versionFile = fullfile(userpath, "jre-11.version");
            apiUrl      = "https://api.adoptium.net/v3/binary/latest/11/ga/linux/x64/jre/hotspot/normal/eclipse";
            
            % 1. Resolve the latest release filename via HTTP headers (no full download)
            [vStatus, latestUrl] = system(sprintf('LD_LIBRARY_PATH="" curl -fsSLI -o /dev/null -w "%%{url_effective}" "%s"', apiUrl));
            latestUrl = strtrim(latestUrl);
            latestUrl = extractBefore(latestUrl + "?", "?");
            
            cachedUrl = "";
            if isfile(versionFile)
                cachedUrl = strtrim(string(fileread(versionFile)));
            end
            
            % 2. Decide whether to download a new archive
            needDownload = ~isfile(cacheTar);
            if vStatus == 0 && ~isempty(latestUrl)
                if latestUrl ~= cachedUrl
                    needDownload = true;
                end
            elseif needDownload
                error("Cannot download JRE 11 from Adoptium");
            end
            
            if needDownload
                disp("Downloading updated JRE 11 archive to MATLAB Drive...");
                tmpTar = cacheTar + ".part";
                [dlStatus, dlOut] = system(sprintf('LD_LIBRARY_PATH="" curl -fsSL -o "%s" "%s"', tmpTar, apiUrl));
                if dlStatus ~= 0
                    if isfile(tmpTar), delete(tmpTar); end
                    error("JRE 11 download failed (status %d): %s", dlStatus, dlOut);
                end
                movefile(tmpTar, cacheTar, "f");
                if vStatus == 0 && ~isempty(latestUrl)
                    writelines(latestUrl, versionFile);
                end
                % Force re-extraction since the archive changed
                if isfolder(localJre)
                    rmdir(localJre, "s");
                end
            end
            
            % 3. Extract cached archive directly to fast local /tmp if not already unpacked
            if ~isfile(fullfile(localJre, "bin", "java"))
                if isfolder(localJre)
                    rmdir(localJre, "s");
                end
                mkdir(localJre);
                disp("Extracting JRE 11...");
                [tarStatus, tarOut] = system(sprintf('tar --exclude="*/legal" -xzf "%s" -C "%s" --strip-components=1', cacheTar, localJre));
                if tarStatus ~= 0
                    rmdir(localJre, "s");
                    error("JRE 11 extraction failed (status %d): %s", tarStatus, tarOut);
                end
            end
            
            % 4. Point MATLAB to the local /tmp copy
            setenv("MATLAB_JAVA", localJre);
            jenv(localJre);
        end
    end
    
    disp(sprintf("Loading JRE %s", java.lang.System.getProperty("java.version")))

    % Get java dynamic path
    djp = javaclasspath("-dynamic");

    if ~any(contains(djp, jarPath))
        % JAR not in path, add it
        javaaddpath(jarPath);
    end

    isInitialized = true;
end
