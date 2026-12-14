package jp.ac.jec.cm0106.svlinksample;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class JsonHelper {
    public static ArrayList<RankItem> parseJson(String strJson) {
        ArrayList<RankItem> list = new ArrayList<RankItem>();
        try {
            JSONArray ary = new JSONArray(strJson);
            for (int i = 0; i < ary.length(); i++) {
                JSONObject entry = ary.getJSONObject(i);
                list.add(parseToItem(entry, i + 1));
            }
        } catch (Exception e) {
            Log.e("JsonHelper", e.getMessage(), e);
        }
        return list;
    }

    public static RankItem parseToItem(JSONObject json, int rank) throws JSONException {
        RankItem tmp = new RankItem();
        tmp.setRank(rank);
        tmp.setName(json.getString("name"));
        tmp.setScore(json.getString("score"));
        return tmp;
    }
}
