package com.example.talisence;

import android.os.AsyncTask;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class Partydtls extends AsyncTask<Void,Void,Void>
{
    String data ="";
    String singleParsed1 ="";
    public String pwd;
    public String id;
    @Override
    protected Void doInBackground(Void... voids) {
        try {
            //URL url = new URL("http://210.212.241.79:8080/TA/rest/fetchPartyDtls?partyCode="+partycode);
            URL url = new URL("http://34.69.254.56:8001/abcd1?e_id="+id+"&e_pwd="+pwd);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            InputStream inputStream = httpURLConnection.getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            String line = "";
            while(line != null)
            {
                line = bufferedReader.readLine();
                data = data + line;
            }

            JSONObject JO = new JSONObject(data);
           singleParsed1 =  "   NAME          : " + JO.get("f_name")+" "+JO.get("l_name")+"\n\n"+
                    "   PHONENO  : " + JO.get("phno") + "\n\n"+
                   "   DATE OF BIRTH : " + JO.get("dob") + "\n\n"+
                   "   SALARY  : " + JO.get("salary") + "\n\n"+
                   "   STREET  : " + JO.get("street") + "\n\n"+
                   "   CITY  : " + JO.get("city") + "\n\n"+
                   "   PIN  : " + JO.get("pin") + "\n\n";
             //singleParsed1 =  "   role         : " + JO.get("role");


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

       SecondActivity.data1.setText(this.singleParsed1);

    }

}