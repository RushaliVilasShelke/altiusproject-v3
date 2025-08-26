package cc.altius.base;

import java.io.IOException;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import cc.altius.utility.Utility;
import test.UserDetails;

/**
 * @author ${Kartik Gavhale}
 *
 * ${Automation}
 */


/*
 * 1. Copy paste the given method for creating different dataProvioder
 * 2. Change the Json path as per requirements
 * 3. Change to object class name as required
 * 
 */

public class dataProvider
{
	
	@DataProvider(name="loginjson")
	public Object[][] getLoginData() throws IOException
	{
		String jsonPath = "/Resource/LoginDetails.json";                                     // ------please change the path for json folder
		List<UserDetails> data = new Gson().fromJson(Utility.getJsonData(System.getProperty("user.dir")+jsonPath),
				new TypeToken<List<UserDetails>>(){}.getType());//convert json into a list of userdetails
		return data.stream()
		        .map(userDetails -> new Object[] { userDetails })                           //----------Change the object as per requirement
		        .toArray(Object[][]::new);
	}

}
