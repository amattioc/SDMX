package it.bancaditalia.oss.sdmx.it;

import static it.bancaditalia.oss.sdmx.client.SdmxClientHandler.getDimensions;
import static java.util.regex.Pattern.quote;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.matchesPattern;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.Collection;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameter;
import org.junit.runners.Parameterized.Parameters;

import it.bancaditalia.oss.sdmx.api.Codelist;
import it.bancaditalia.oss.sdmx.api.Dimension;
import it.bancaditalia.oss.sdmx.exceptions.SdmxException;

@RunWith(Parameterized.class)
public class DimensionsIT
{
	@Parameters(name="{0} - {1}")
    public static Collection<Object[]> data() {
        return FilterProvidersToTest.filter(new Object[][] {
			{ "ABS",         "ATSI_BIRTHS_SUMM",                      0, "MEASURE",       "ABS/CL_BIRTHS_MEASURE"  },
			{ "ECB",         "EXR",                                   0, "FREQ",          "ECB/CL_FREQ",           },
			{ "DEMO_SDMXV3", "EXR",                                   0, "FREQ",          "ECB/CL_FREQ",           },
			{ "WITS",        "DF_WITS_Tariff_TRAINS",                 0, "FREQ",          "WBG_WITS/CL_FREQ_WITS", },
			{ "UNDATA",      "DF_UNDATA_COUNTRYDATA",                 0, "FREQ",          "IAEG/CL_FREQ_MDG",      },
			{ "ISTAT",       "144_125",                               0, "FREQ",          "IT1/CL_FREQ",           },
			{ "ISTAT_RI",    "101_1015",                              0, "FREQ",          "IT1/CL_FREQ",           },
			{ "INSEE",       "CNA-2010-CONSO-SI",                     0, "FREQ",          "FR1/CL_PERIODICITE",    },
			{ "INEGI",       "DF_STEI",                               0, "REF_AREA",      "SDMX/CL_AREA",          },
			{ "ILO",         "DF_EMP_TEMP_SEX_AGE_NB", 	              0, "REF_AREA",      "ILO/CL_AREA",           },
			{ "EUROSTAT",    "prc_hicp_midx",                         0, "freq",          "ESTAT/FREQ",            },
			{ "IMF2",        "DS-WHDREO",                             0, "FREQ",          "IMF/CL_FREQ",           },
			{ "IMF",         "CPI",                                   0, "COUNTRY",       "IMF/CL_COUNTRY",        },
			{ "OECD",        "QNA",                                   0, "LOCATION",      "OECD/CL_QNA_LOCATION",  },
			{ "OECD_NEW",    "DSD_NAMAIN1@DF_QNA_EXPENDITURE_CAPITA", 0, "FREQ",          "SDMX/CL_FREQ",          },
			{ "OECD_SDMXV3", "DSD_NAMAIN1@DF_QNA_EXPENDITURE_CAPITA", 0, "FREQ",          "SDMX/CL_FREQ",          },
			{ "WB",          "WDI",                                   1, "SERIES",        "WB/CL_SERIES_WDI",      },
			{ "BBK",         "BBASV",                                 0, "BBK_STD_FREQ",  "BBK/CL_BBK_STD_FREQ",   }
		}, 0);
    }

	@Parameter(0) public String provider;
    @Parameter(1) public String dataflow;
    @Parameter(2) public int position;
    @Parameter(3) public String expectedDimensionID;
    @Parameter(4) public String expectedCodelistId;

	@Test
	public void testDimensionsAndCodes() throws SdmxException 
	{
		List<Dimension> dimensions = getDimensions(provider, dataflow);
		assertNotNull("Null getDimensions result", dimensions);
		assertTrue("Not enough dimensions in result", dimensions.size() > position);
		Dimension dim = dimensions.get(position);
		assertEquals("Wrong dimension id in position " + position, expectedDimensionID, dim.getId());
		Codelist codelist = (Codelist) dim.getCodeList();
		assertNotNull("Null Codelist for dimension " + dim.getId(), codelist);
		assertThat("Wrong codelist for dimension " + dim.getId(), codelist.getFullIdentifier(), matchesPattern(quote(expectedCodelistId) + "/[0-9]+\\.[0-9]+(\\.[0-9]+)?"));
	}
}
