/* Copyright 2010,2014 Bank Of Italy
*
* Licensed under the EUPL, Version 1.1 or - as soon they
* will be approved by the European Commission - subsequent
* versions of the EUPL (the "Licence");
* You may not use this work except in compliance with the
* Licence.
* You may obtain a copy of the Licence at:
*
*
* http://ec.europa.eu/idabc/eupl
*
* Unless required by applicable law or agreed to in
* writing, software distributed under the Licence is
* distributed on an "AS IS" basis,
* WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either
* express or implied.
* See the Licence for the specific language governing
* permissions and limitations under the Licence.
*/

package it.bancaditalia.oss.sdmx.ut;

import static it.bancaditalia.oss.sdmx.api.SDMXVersion.V2;
import static it.bancaditalia.oss.sdmx.api.SDMXVersion.V3;
import static it.bancaditalia.oss.sdmx.client.Provider.AuthenticationMethods.NONE;
import static org.junit.Assert.assertNotNull;

import java.net.MalformedURLException;

import org.junit.Test;

import it.bancaditalia.oss.sdmx.api.GenericSDMXClient;
import it.bancaditalia.oss.sdmx.client.SDMXClientFactory;
import it.bancaditalia.oss.sdmx.client.SdmxClientHandler;
import it.bancaditalia.oss.sdmx.exceptions.SdmxException;

@SuppressWarnings("javadoc")
public class SdmxInterfaceTest
{
	@Test
	public void testGetAddProvider() throws SdmxException, MalformedURLException
	{
		SdmxClientHandler.addProvider("TESTv2", "http://sdw-wsrest.ecb.europa.eu/service", NONE, false, false, false, "test provider", V2);
		GenericSDMXClient a = SDMXClientFactory.createClient("TESTv2");
		assertNotNull("Add Provider v2 failed", a);
		SdmxClientHandler.addProvider("TESTv3", "http://sdw-wsrest.ecb.europa.eu/service", NONE, false, false, false, "test provider", V3);
		a = SDMXClientFactory.createClient("TESTv3");
		assertNotNull("Add Provider v3 failed", a);
	}

	@Test(expected = SdmxException.class)
	public void getDSDIdentifierFail1() throws SdmxException
	{
		SdmxClientHandler.getDSDIdentifier(null, "FFF");
	}

	@Test(expected = SdmxException.class)
	public void getDSDIdentifierFail2() throws SdmxException
	{
		SdmxClientHandler.getDSDIdentifier("", "FFF");
	}

	@Test(expected = SdmxException.class)
	public void getDSDIdentifierFail3() throws SdmxException
	{
		SdmxClientHandler.getDSDIdentifier("ECB", null);
	}

	@Test(expected = SdmxException.class)
	public void getDSDIdentifierFail4() throws SdmxException
	{
		SdmxClientHandler.getDSDIdentifier("ECB", "");
	}

	@Test(expected = SdmxException.class)
	public void getDSDIdentifierFail5() throws SdmxException
	{
		SdmxClientHandler.getDSDIdentifier("DUMMY", "EXR");
	}

	/* TODO: Move to IT tests
	@Test(expected = SdmxException.class)
	public void getDSDIdentifierFail6() throws SdmxException
	{
		SdmxClientHandler.getDSDIdentifier("ECB", "DUMMY");
	}

	@Test
	public void getDSDIdentifier() throws SdmxException
	{
		DSDIdentifier keyF = SdmxClientHandler.getDSDIdentifier("ECB", "EXR");
		assertNotNull("Null key family for EXR", keyF);
		assertEquals("Wrong Key Family", "ECB_EXR1", keyF.getId());
		assertEquals("Wrong agency", "ECB", keyF.getAgency());
	}
	*/

	@Test(expected = SdmxException.class)
	public void testGetFlowsFail1() throws SdmxException
	{
		SdmxClientHandler.getFlows(null, null);
	}

	@Test(expected = SdmxException.class)
	public void testGetFlowsFail2() throws SdmxException
	{
		SdmxClientHandler.getFlows("", null);
	}

	/* TODO: Move to IT tests
	@Test
	public void testGetFlows() throws SdmxException
	{
		Map<String, String> f = SdmxClientHandler.getFlows("EUROSTAT", "prc_hicp_midx");
		assertNotNull("Null getFlows result", f);
		assertEquals("Wrong number of results for prc_hicp_midx", 1, f.size());
		String descr = f.get("prc_hicp_midx");
		assertEquals("Wrong description for prc_hicp_midx", "HICP (2015 = 100) - monthly data (index)", descr);
		f = SdmxClientHandler.getFlows("EUROSTAT", null);
		assertEquals("Wrong number of results for prc_hicp_midx", f.size() > 0, true);
		f = SdmxClientHandler.getFlows("EUROSTAT", "");
		assertEquals("Wrong number of results for prc_hicp_midx", f.size() > 0, true);
		f = SdmxClientHandler.getFlows("EUROSTAT", "pippo");
		assertEquals("Wrong number of results for pippo", f.size() == 0, true);
	}
	*/
	
	@Test(expected = SdmxException.class)
	public void testGetDimensionsFail1() throws SdmxException
	{
		SdmxClientHandler.getDimensions(null, "EXR");
	}

	@Test(expected = SdmxException.class)
	public void testGetDimensionsFail2() throws SdmxException
	{
		SdmxClientHandler.getDimensions("", "EXR");
	}

	@Test(expected = SdmxException.class)
	public void testGetDimensionsFail3() throws SdmxException
	{
		SdmxClientHandler.getDimensions("ECB", null);
	}

	@Test(expected = SdmxException.class)
	public void testGetDimensionsFail4() throws SdmxException
	{
		SdmxClientHandler.getDimensions("ECB", "");
	}

	/* TODO: Move to IT tests
	@Test(expected = SdmxException.class)
	public void testGetDimensionsFail5() throws SdmxException
	{
		SdmxClientHandler.getDimensions("ECB", "FFF");
	}
	*/
	
	@Test(expected = SdmxException.class)
	public void testGetCodesFail1() throws SdmxException
	{
		SdmxClientHandler.getCodes(null, "EXR", "FREQ");
	}

	@Test(expected = SdmxException.class)
	public void testGetCodesFail2() throws SdmxException
	{
		SdmxClientHandler.getCodes("", "EXR", "FREQ");
	}

	@Test(expected = SdmxException.class)
	public void testGetCodesFail3() throws SdmxException
	{
		SdmxClientHandler.getCodes("ECB", null, "FREQ");
	}

	@Test(expected = SdmxException.class)
	public void testGetCodesFail4() throws SdmxException
	{
		SdmxClientHandler.getCodes("ECB", "", "FREQ");
	}

	@Test(expected = SdmxException.class)
	public void testGetCodesFail5() throws SdmxException
	{
		SdmxClientHandler.getCodes("ECB", "EXR", null);
	}

	@Test(expected = SdmxException.class)
	public void testGetCodesFail6() throws SdmxException
	{
		SdmxClientHandler.getCodes("ECB", "EXR", "");
	}

	/* TODO: Move to IT tests
	@Test(expected = SdmxException.class)
	public void testGetCodesFail7() throws SdmxException
	{
		SdmxClientHandler.getCodes("ECB", "DUMMY", "FREQ");
	}

	@Test(expected = SdmxException.class)
	public void testGetCodesFail8() throws SdmxException
	{
		SdmxClientHandler.getCodes("ECB", "EXR", "DUMMY");
	}
	*/
	
	@Test(expected = SdmxException.class)
	public void testGetTimeSeriesFail1() throws SdmxException
	{
		SdmxClientHandler.getTimeSeries(null, "EXR.A.GBP+USD.EUR.SP00.A", null, null, false, null, false);
	}

	@Test(expected = SdmxException.class)
	public void testGetTimeSeriesFail2() throws SdmxException
	{
		SdmxClientHandler.getTimeSeries("", "EXR.A.GBP+USD.EUR.SP00.A", null, null, false, null, false);
	}

	@Test(expected = SdmxException.class)
	public void testGetTimeSeriesFail3() throws SdmxException
	{
		SdmxClientHandler.getTimeSeries("DUMMY", "EXR.A.USD.EUR.SP00.A", null, null, false, null, false);
	}
	
	@Test(expected = SdmxException.class)
	public void testGetTimeSeriesFail4() throws SdmxException
	{
		//dataflow cannot be in series key and in dataflow argument
		SdmxClientHandler.getTimeSeries2("ECB", "EXR", "EXR.A.USD.EUR.SP00.A", null, null, null, "all", "all", null, false);
	}

	@Test(expected = SdmxException.class)
	public void testGetTimeSeriesFail5() throws SdmxException
	{
		//dataflow must be present if series key is not specified at all
		SdmxClientHandler.getTimeSeries2("ECB", null, null, "c[FREQ]=A", null, null, "all", "all", null, false);
	}
	
	@Test(expected = SdmxException.class)
	public void testGetTimeSeriesFail6() throws SdmxException
	{
		//dataflow must be present as argument or in series key - no results here
		SdmxClientHandler.getTimeSeries2("ECB", null, "A.USD.EUR.SP00.A", "c[FREQ]=A", null, null, "all", "all", null, false);
	}
}
