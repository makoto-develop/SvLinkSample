package jp.ac.jec.cm0106.svlinksample;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.util.ArrayList;

import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class MainActivity extends AppCompatActivity {
    private RowModelAdapter adapter;

    class RowModelAdapter extends ArrayAdapter<RankItem> {
        RowModelAdapter(Context context) {
            super(context, R.layout.row_item);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            final RankItem item = getItem(position);
            if (convertView == null) {
                LayoutInflater inflater = getLayoutInflater();
                convertView = inflater.inflate(R.layout.row_item, null);
            }
            if (item != null) {
                TextView txt1 = (TextView) convertView.findViewById(R.id.txtRank);
                if (txt1 != null) {
                    txt1.setText(String.valueOf(item.getRank()));
                }
                TextView txt2 = (TextView) convertView.findViewById(R.id.txtName);
                if (txt2 != null) {
                    txt2.setText(item.getName());
                }
                TextView txt3 = (TextView) convertView.findViewById(R.id.txtScore);
                if (txt3 != null) {
                    txt3.setText(item.getScore());
                }
            }
            return convertView;
        }
    }

    public void setListView(ArrayList<RankItem> items) {
        adapter = new RowModelAdapter(this);
        for (RankItem tmp : items) {
            adapter.add(tmp);
        }
        ListView list = (ListView) findViewById(R.id.listView1);
        list.setAdapter(adapter);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnClose).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        findViewById(R.id.btnEntry).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, EntryActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        Uri.Builder uriBuilder = new Uri.Builder();
        uriBuilder.scheme("http");
        // ---エミュレータからローカル PC に接続する場合
        uriBuilder.encodedAuthority("10.0.2.2:8080");
        // ---lolipop へ接続する場合
        // uriBuilder.encodedAuthority("24cm0106.main.jp");
        uriBuilder.path("websys2/json.php");

        loadSvData(uriBuilder);
    }

    private void loadSvData(Uri.Builder uriBuilder) {
        final Request request = new Request.Builder().url(uriBuilder.toString()).build();
        final OkHttpClient client = new OkHttpClient.Builder().build();

        client.newCall(request).enqueue(new okhttp3.Callback() {
            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.body() == null) {
                    return;
                }
                final String resString = response.body().string(); // データ取得
                final ArrayList<RankItem> ary = JsonHelper.parseJson(resString);
                Handler handler = new Handler(Looper.getMainLooper());
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        setListView(ary); // 表示更新
                    }
                });
            }

            @Override
            public void onFailure(Call call, IOException arg1) {
                Log.e("MainActivity", "Request failed", arg1);
            }
        });
    }
}
