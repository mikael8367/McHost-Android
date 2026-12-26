package com.google.android.gms.internal.consent_sdk;

import android.util.Log;
import android.webkit.WebSettings;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Queue;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15979b;

    public /* synthetic */ j(Object obj, int i4) {
        this.f15978a = i4;
        this.f15979b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f15978a;
        Object obj = this.f15979b;
        switch (i4) {
            case 0:
                ((m) obj).c(new n1(4, "Web view timed out."));
                break;
            case 1:
                ((q) obj).a();
                break;
            case 2:
                a0 a0Var = (a0) obj;
                AtomicReference atomicReference = a0Var.f15891k;
                String str = (String) a0Var.f15882a.get();
                if (str == null) {
                    Log.w("UserMessagingPlatform", "Metrics reporting URL is not set yet.");
                } else {
                    int size = ((Queue) atomicReference.get()).size();
                    for (int i10 = 0; i10 < size; i10++) {
                        s2 s2Var = (s2) ((Queue) atomicReference.get()).poll();
                        if (s2Var != null) {
                            try {
                                HttpURLConnection httpURLConnection = (HttpURLConnection) new URI(str).toURL().openConnection();
                                httpURLConnection.setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent(a0Var.f15883b));
                                httpURLConnection.setConnectTimeout(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
                                httpURLConnection.setReadTimeout(30000);
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.setRequestMethod("POST");
                                httpURLConnection.setRequestProperty("Content-Type", "application/protobuf");
                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                int iC = s2Var.c();
                                Logger logger = k5.f15993g;
                                if (iC > 4096) {
                                    iC = 4096;
                                }
                                k5 k5Var = new k5(outputStream, iC);
                                s2Var.a(k5Var);
                                if (k5Var.f15998e > 0) {
                                    k5Var.j();
                                }
                                int responseCode = httpURLConnection.getResponseCode();
                                if (responseCode != 200 && responseCode != 204) {
                                    Log.w("UserMessagingPlatform", "Fail to ping metrics reporting URL: Http error code - " + responseCode + ".\n" + (httpURLConnection.getErrorStream() != null ? new Scanner(httpURLConnection.getErrorStream()).useDelimiter("\\A").next() : null));
                                    ((Queue) atomicReference.get()).add(s2Var);
                                }
                            } catch (IOException e10) {
                                Log.w("UserMessagingPlatform", "Fail to ping metrics reporting URL: ".concat(String.valueOf(e10.getMessage())));
                                ((Queue) atomicReference.get()).add(s2Var);
                            } catch (URISyntaxException e11) {
                                Log.w("UserMessagingPlatform", "Metrics reporting URL " + str + " is not valid: " + e11.getMessage());
                            }
                        }
                    }
                }
                break;
            default:
                ((ja.b) obj).d();
                break;
        }
    }
}
