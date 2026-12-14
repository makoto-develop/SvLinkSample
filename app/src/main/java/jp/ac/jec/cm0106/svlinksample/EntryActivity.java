package jp.ac.jec.cm0106.svlinksample;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class EntryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(final Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entry);

        findViewById(R.id.btnClose2).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        findViewById(R.id.btnEntry2).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                RankItem item = getItemData();

                Uri.Builder uriBuilder = new Uri.Builder();
                uriBuilder.scheme("http");
                // ---エミュレータからローカル PC に接続する場合
                uriBuilder.encodedAuthority("10.0.2.2:8080");
                // ---lolipop へ接続する場合
                // uriBuilder.encodedAuthority("24cm0106.main.jp");
                uriBuilder.path("websys2/insertdb.php");

                saveData(uriBuilder, item);
            }
        });
    }

    private RankItem getItemData() {
        EditText edtName = findViewById(R.id.edtName);
        EditText edtScore = findViewById(R.id.edtScore);

        RankItem tmp = new RankItem();
        tmp.setName(edtName.getText().toString());
        tmp.setScore(edtScore.getText().toString());
        return tmp;
    }

    private void saveData(Uri.Builder uriBuilder, RankItem item) {
        final FormBody.Builder formBuilder = new FormBody.Builder();
        formBuilder.add("namae", item.getName());
        formBuilder.add("tensu", item.getScore());
        RequestBody requestBody = formBuilder.build();

        final Request request = new Request.Builder()
                .url(uriBuilder.toString())
                .post(requestBody)
                .build();

        final OkHttpClient client = new OkHttpClient.Builder().build();

        client.newCall(request).enqueue(new okhttp3.Callback() {
            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.body() != null) {
                    final String resString = response.body().string();
                    Log.d("response", resString); // debug
                }
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        finish();
                    }
                });
            }

            @Override
            public void onFailure(Call call, IOException arg1) {
                Log.e("EntryActivity", "Request failed", arg1);
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        finish();
                    }
                });
            }
        });
    }
}
