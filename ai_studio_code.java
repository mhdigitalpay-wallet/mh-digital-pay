package com.mhdigitalpay.wallet.network;

import android.os.Handler;
import android.os.Looper;
import org.json.JSONObject;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class ApiClient {
    private static final String BASE_URL = "https://www.mhdigitalpay.top/api";
    private static final OkHttpClient client = new OkHttpClient();
    private static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    private static String authToken = "";

    public interface ApiCallback {
        void onSuccess(JSONObject response);
        void onError(String error);
    }

    public static void setAuthToken(String token) {
        authToken = token;
    }

    public static void post(String endpoint, JSONObject jsonBody, ApiCallback callback) {
        RequestBody body = RequestBody.create(jsonBody.toString(), JSON);
        Request.Builder builder = new Request.Builder()
                .url(BASE_URL + endpoint)
                .post(body);
        
        if (!authToken.isEmpty()) {
            builder.addHeader("Authorization", "Bearer " + authToken);
        }

        client.newCall(builder.build()).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                new Handler(Looper.getMainLooper()).post(() -> callback.onError(e.getMessage()));
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                String respStr = response.body() != null ? response.body().string() : "";
                new Handler(Looper.getMainLooper()).post(() -> {
                    try {
                        JSONObject jsonObj = new JSONObject(respStr);
                        if (response.isSuccessful()) {
                            callback.onSuccess(jsonObj);
                        } else {
                            callback.onError(jsonObj.optString("error", "Server error occurred."));
                        }
                    } catch (Exception e) {
                        callback.onError("Invalid response format.");
                    }
                });
            }
        });
    }

    public static void get(String endpoint, ApiCallback callback) {
        Request.Builder builder = new Request.Builder()
                .url(BASE_URL + endpoint)
                .get();
        
        if (!authToken.isEmpty()) {
            builder.addHeader("Authorization", "Bearer " + authToken);
        }

        client.newCall(builder.build()).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                new Handler(Looper.getMainLooper()).post(() -> callback.onError(e.getMessage()));
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                String respStr = response.body() != null ? response.body().string() : "";
                new Handler(Looper.getMainLooper()).post(() -> {
                    try {
                        JSONObject jsonObj = new JSONObject(respStr);
                        if (response.isSuccessful()) {
                            callback.onSuccess(jsonObj);
                        } else {
                            callback.onError(jsonObj.optString("error", "Server error occurred."));
                        }
                    } catch (Exception e) {
                        callback.onError("Invalid response format.");
                    }
                });
            }
        });
    }
}