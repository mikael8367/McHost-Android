package h8;

import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.gms.internal.ads.qv;
import com.google.android.gms.internal.ads.yl;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qv f23179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f23180d = new Bundle();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f23182f;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public m(JsonReader jsonReader, qv qvVar) throws IOException {
        Bundle bundle;
        this.f23181e = -1L;
        this.f23182f = -1L;
        this.f23179c = qvVar;
        HashMap map = new HashMap();
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName = strNextName == null ? "" : strNextName;
            switch (strNextName.hashCode()) {
                case -1573145462:
                    if (strNextName.equals("start_time")) {
                        this.f23181e = jsonReader.nextLong();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                case -995427962:
                    if (strNextName.equals("params")) {
                        strNextString = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                case -271442291:
                    if (strNextName.equals("signal_dictionary")) {
                        map = new HashMap();
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            map.put(jsonReader.nextName(), jsonReader.nextString());
                        }
                        jsonReader.endObject();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                case 1725551537:
                    if (strNextName.equals("end_time")) {
                        this.f23182f = jsonReader.nextLong();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        this.f23177a = strNextString;
        jsonReader.endObject();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                this.f23180d.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.V2)).booleanValue() || qvVar == null || (bundle = qvVar.I) == null) {
            return;
        }
        bundle.putLong("get-signals-sdkcore-start", this.f23181e);
        bundle.putLong("get-signals-sdkcore-end", this.f23182f);
    }
}
