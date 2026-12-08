package cp.accont_tools.ofd;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cp.accont_tools.entity.InputDoc;
import cp.accont_tools.utils.Give;
import cp.accont_tools.utils.StringHandler;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

@Service
public class OfdIntegra {
	
	@Autowired
	StringHandler stringHandler;
	@Autowired
	Give give;
	
	private String ofdToken;
	
	public List<InputDoc> getReceipts(String dateFrom, String dateTo) throws IOException {
		List<InputDoc> receiptList = new ArrayList<InputDoc>();	
		String urlString = "https://ferma.ofd.ru/api/kkt/cloud/stats/receipts/extended?AuthToken="+ofdToken+"&dateFromIncl="+dateFrom+"&dateToIncl="+dateTo;
		
		System.out.println("token "+ofdToken);
				
		OkHttpClient client = new OkHttpClient();
		
		Request request = new Request.Builder()
				.url(urlString)
				.method("GET", null)				
				.build();
		
		Response response = client.newCall(request).execute();
		
		String jsonStr = response.body().string();
		System.out.println(jsonStr);
		JSONObject job = new JSONObject(jsonStr);
		JSONObject dataObj = job.getJSONObject("Data");
		JSONArray receiptArray = dataObj.getJSONArray("Receipts");
		
		for(int i=0; i<receiptArray.length(); i++) {
			JSONObject receipt = receiptArray.getJSONObject(i);
			JSONArray items = receipt.getJSONArray("Items");
			for(int k=0; k<items.length(); k++) {
				JSONObject item = items.getJSONObject(k);
				InputDoc doc = new InputDoc();
				doc.setMerchfull(item.get("Name").toString());
				doc.setMerchand(give.getMerchToken(doc.getMerchfull()));
				doc.setStrDate(receipt.getString("DocDateTime").substring(0,16));
				doc.setQuantity(item.getDouble("Quantity"));
				doc.setCash(receipt.getDouble("CashSumm")/100);
				doc.setBank(receipt.getDouble("ECashSumm")/100);
				doc.setRevenue(receipt.getDouble("TotalSumm")/100);
				doc.setCdate(give.convertToDate(doc.getStrDate(), 2));
				receiptList.add(doc);
			}
		}
		
		return receiptList;
	}

	
	
	public String getToken() throws IOException {
		
		OkHttpClient client = new OkHttpClient();

		MediaType JSON = MediaType.parse("application/json; charset=utf-8");
		String json = "{\"Login\": \"72225\",\"Password\": \"Xr7196178Dl\"}";
		//System.out.println(json);
		RequestBody body = RequestBody.create(json, JSON);
		
		Request request = new Request.Builder()
				.url("https://ferma.ofd.ru/api/Authorization/CreateAuthToken")
				.post(body)
				.build();
				
		Response response = client.newCall(request).execute();	
			
		String jsonToken = response.body().string();
		ofdToken = new JSONObject(jsonToken).getJSONObject("Data").getString("AuthToken");
		//System.out.println("token "+ofdToken);
		return ofdToken;
	}
	
	
	

}
