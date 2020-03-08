package com.example.talisence;

import android.os.AsyncTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class Dues extends AsyncTask<Void,Void,Void>
{
    String data ="";
    String dataParsed = "";
    String singleParsed ="";
    public String partycode;
    @Override
    protected Void doInBackground(Void... voids) {
        try {
            URL url = new URL("http://210.212.241.79:8080/TA/rest/fetchDues?partyCode="+partycode);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            InputStream inputStream = httpURLConnection.getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            String line = "";
            while(line != null){
                line = bufferedReader.readLine();
                data = data + line;
            }

            JSONArray JA = new JSONArray(data);
            for(int i =0 ;i <JA.length(); i++){
                JSONObject JO = (JSONObject) JA.get(i);
                singleParsed =  "   DUE         :   Rs " + JO.get("dues") + "\n"+
                        "   MONTH  :   " + JO.get("month") + "\n"+
                        "   YEAR       :   " + JO.get("year") + "\n";

                dataParsed = dataParsed + singleParsed +"\n" ;
            }

        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    protected void onPostExecute(Void aVoid) {
        super.onPostExecute(aVoid);

        ThirdActivity.data.setText(this.dataParsed);


    }

}
