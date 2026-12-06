
package com.supptic.spamguard.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    private static final String BASE_URL = "http://10.0.2.2:8000/";

    private static Retrofit retrofit;
    private static SpamGuardApi api;

    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

    public static SpamGuardApi getApi() {
        if (api == null) {
            api = getClient().create(SpamGuardApi.class);
        }
        return api;
    }
}
