package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jq0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f9466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f9472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f9474i;
    public final ob1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Bundle f9475k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f9476l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f9477m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f9478n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final JSONObject f9479o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final JSONObject f9480p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f9481q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f9482r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f9483s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f9484t;

    public jq0(JsonReader jsonReader) throws IOException {
        String str;
        List listR = Collections.EMPTY_LIST;
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jsonReader.beginObject();
        String str2 = "";
        int iNextInt = 0;
        String strNextString = "";
        String strNextString2 = strNextString;
        String strNextString3 = strNextString2;
        String strNextString4 = strNextString3;
        String strNextString5 = strNextString4;
        String strNextString6 = strNextString5;
        String strNextString7 = strNextString6;
        boolean zNextBoolean = false;
        ob1 ob1Var = null;
        long j = -1;
        long j10 = -1;
        long jNextLong = 0;
        int iNextInt2 = -1;
        int iMax = 1;
        int iNextInt3 = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (Objects.equals(strNextName, "nofill_urls")) {
                listR = kb.a2.r(jsonReader);
            } else if ("refresh_interval".equals(strNextName)) {
                iNextInt = jsonReader.nextInt();
            } else if (Objects.equals(strNextName, "refresh_load_delay_time_interval")) {
                iNextInt2 = jsonReader.nextInt();
            } else if ("gws_query_id".equals(strNextName)) {
                strNextString = jsonReader.nextString();
            } else if ("analytics_query_ad_event_id".equals(strNextName)) {
                strNextString2 = jsonReader.nextString();
            } else if ("is_idless".equals(strNextName)) {
                zNextBoolean = jsonReader.nextBoolean();
            } else if ("response_code".equals(strNextName)) {
                iNextInt3 = jsonReader.nextInt();
            } else {
                if ("latency".equals(strNextName)) {
                    jNextLong = jsonReader.nextLong();
                } else {
                    ul ulVar = yl.O9;
                    str = str2;
                    v7.r rVar = v7.r.f34166e;
                    long j11 = j;
                    wl wlVar = rVar.f34169c;
                    wl wlVar2 = rVar.f34169c;
                    if (((Boolean) wlVar.a(ulVar)).booleanValue() && "public_error".equals(strNextName) && jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        ob1 ob1Var2 = new ob1();
                        jsonReader.beginObject();
                        String strNextString8 = str;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            int iHashCode = strNextName2.hashCode();
                            if (iHashCode != -1724546052) {
                                if (iHashCode == 3059181 && strNextName2.equals("code")) {
                                    jsonReader.nextInt();
                                } else {
                                    jsonReader.skipValue();
                                }
                            } else if (strNextName2.equals("description")) {
                                strNextString8 = jsonReader.nextString();
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        ob1Var2.f11289b = strNextString8;
                        ob1Var = ob1Var2;
                    } else if ("bidding_data".equals(strNextName)) {
                        strNextString3 = jsonReader.nextString();
                    } else {
                        if (((Boolean) wlVar2.a(yl.f15006gc)).booleanValue() && Objects.equals(strNextName, "topics_should_record_observation")) {
                            jsonReader.nextBoolean();
                        } else if ("adapter_response_replacement_key".equals(strNextName)) {
                            strNextString7 = jsonReader.nextString();
                        } else if ("response_info_extras".equals(strNextName)) {
                            if (((Boolean) wlVar2.a(yl.X7)).booleanValue()) {
                                try {
                                    Bundle bundleX = kb.a2.x(kb.a2.s(jsonReader));
                                    if (bundleX != null) {
                                        bundle = bundleX;
                                    }
                                } catch (IOException | JSONException unused) {
                                    j = j11;
                                } catch (IllegalStateException unused2) {
                                    jsonReader.skipValue();
                                    j = j11;
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        } else if ("adRequestPostBody".equals(strNextName)) {
                            if (((Boolean) wlVar2.a(yl.Va)).booleanValue()) {
                                strNextString5 = jsonReader.nextString();
                            } else {
                                jsonReader.skipValue();
                            }
                        } else if (!"adRequestUrl".equals(strNextName)) {
                            ul ulVar2 = yl.Wa;
                            if (((Boolean) wlVar2.a(ulVar2)).booleanValue() && Objects.equals(strNextName, "adResponseBody")) {
                                strNextString6 = jsonReader.nextString();
                            } else if (((Boolean) wlVar2.a(ulVar2)).booleanValue() && Objects.equals(strNextName, "adResponseHeaders")) {
                                jSONObject = kb.a2.s(jsonReader);
                            } else {
                                if (Objects.equals(strNextName, "max_parallel_renderers")) {
                                    iMax = Math.max(1, jsonReader.nextInt());
                                } else if (((Boolean) wlVar2.a(yl.f14972eb)).booleanValue() && Objects.equals(strNextName, "inspector_ad_transaction_extras")) {
                                    jSONObject2 = kb.a2.s(jsonReader);
                                } else if (((Boolean) wlVar2.a(yl.W2)).booleanValue() && Objects.equals(strNextName, "latency_extras")) {
                                    try {
                                        Bundle bundleX2 = kb.a2.x(kb.a2.s(jsonReader));
                                        if (bundleX2 != null) {
                                            double d10 = bundleX2.getDouble("start_time");
                                            j10 = (d10 > 9.223372036854776E18d || d10 < -9.223372036854776E18d) ? -1L : (long) d10;
                                            double d11 = bundleX2.getDouble("end_time");
                                            j = (d11 > 9.223372036854776E18d || d11 < -9.223372036854776E18d) ? -1L : (long) d11;
                                        }
                                    } catch (IOException | JSONException unused3) {
                                    } catch (IllegalStateException unused4) {
                                        jsonReader.skipValue();
                                    }
                                } else {
                                    jsonReader.skipValue();
                                }
                                j = j11;
                            }
                        } else if (((Boolean) wlVar2.a(yl.Va)).booleanValue()) {
                            strNextString4 = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                        j = j11;
                    }
                    j = j11;
                }
                str2 = str;
            }
            str = str2;
            str2 = str;
        }
        long j12 = j;
        jsonReader.endObject();
        this.f9466a = listR;
        this.f9468c = iNextInt;
        if (((Boolean) in.f9100e.o()).booleanValue()) {
            this.f9469d = -1;
        } else {
            ob obVar = tm.f13275a;
            if (((Long) obVar.o()).longValue() > -1) {
                this.f9469d = ((Long) obVar.o()).intValue();
            } else {
                this.f9469d = iNextInt2;
            }
        }
        this.f9467b = strNextString;
        this.f9470e = strNextString2;
        this.f9471f = iNextInt3;
        this.f9472g = jNextLong;
        this.j = ob1Var;
        this.f9473h = zNextBoolean;
        this.f9474i = strNextString3;
        this.f9475k = bundle;
        this.f9476l = strNextString4;
        this.f9477m = strNextString5;
        this.f9478n = strNextString6;
        this.f9479o = jSONObject;
        this.f9480p = jSONObject2;
        this.f9481q = strNextString7;
        ob obVar2 = gn.f8322a;
        this.f9482r = ((Long) obVar2.o()).longValue() > 0 ? ((Long) obVar2.o()).intValue() : iMax;
        this.f9483s = j10;
        this.f9484t = j12;
    }
}
