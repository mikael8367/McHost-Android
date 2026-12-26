package qc;

import android.content.Context;
import android.content.res.Resources;
import cf.j3;
import com.unity3d.services.core.network.model.HttpRequest;
import java.net.URI;
import wc.c0;
import wc.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final oc.a f30460e = oc.a.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0 f30461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f30462d;

    public c(c0 c0Var, Context context) {
        this.f30462d = context;
        this.f30461c = c0Var;
    }

    @Override // qc.e
    public final boolean a() {
        URI uriCreate;
        c0 c0Var = this.f30461c;
        String url = c0Var.getUrl();
        boolean zIsEmpty = url == null ? true : url.trim().isEmpty();
        oc.a aVar = f30460e;
        if (zIsEmpty) {
            aVar.f("URL is missing:" + c0Var.getUrl());
            return false;
        }
        String url2 = c0Var.getUrl();
        if (url2 == null) {
            uriCreate = null;
        } else {
            try {
                uriCreate = URI.create(url2);
            } catch (IllegalArgumentException | IllegalStateException e10) {
                aVar.g("getResultUrl throws exception %s", e10.getMessage());
                uriCreate = null;
            }
        }
        if (uriCreate == null) {
            aVar.f("URL cannot be parsed");
            return false;
        }
        Context context = this.f30462d;
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("firebase_performance_whitelisted_domains", "array", context.getPackageName());
        if (identifier != 0) {
            oc.a.d().a("Detected domain allowlist, only allowlisted domains will be measured.");
            if (j3.f4027e == null) {
                j3.f4027e = resources.getStringArray(identifier);
            }
            String host = uriCreate.getHost();
            if (host != null) {
                String[] strArr = j3.f4027e;
                int length = strArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        aVar.f("URL fails allowlist rule: " + uriCreate);
                        return false;
                    }
                    if (host.contains(strArr[i4])) {
                        break;
                    }
                    i4++;
                }
            }
        }
        String host2 = uriCreate.getHost();
        if (host2 == null || host2.trim().isEmpty() || host2.length() > 255) {
            aVar.f("URL host is null or invalid");
            return false;
        }
        String scheme = uriCreate.getScheme();
        if (scheme == null || (!"http".equalsIgnoreCase(scheme) && !HttpRequest.DEFAULT_SCHEME.equalsIgnoreCase(scheme))) {
            aVar.f("URL scheme is null or invalid");
            return false;
        }
        if (uriCreate.getUserInfo() != null) {
            aVar.f("URL user info is null");
            return false;
        }
        int port = uriCreate.getPort();
        if (port != -1 && port <= 0) {
            aVar.f("URL port is less than or equal to 0");
            return false;
        }
        z zVarW = c0Var.F() ? c0Var.w() : null;
        if (zVarW == null || zVarW == z.HTTP_METHOD_UNKNOWN) {
            aVar.f("HTTP Method is null or invalid: " + c0Var.w());
            return false;
        }
        if (c0Var.G() && c0Var.x() <= 0) {
            aVar.f("HTTP ResponseCode is a negative value:" + c0Var.x());
            return false;
        }
        if (c0Var.H()) {
            if (!(c0Var.z() >= 0)) {
                aVar.f("Request Payload is a negative value:" + c0Var.z());
                return false;
            }
        }
        if (c0Var.I()) {
            if (!(c0Var.A() >= 0)) {
                aVar.f("Response Payload is a negative value:" + c0Var.A());
                return false;
            }
        }
        if (!c0Var.E() || c0Var.u() <= 0) {
            aVar.f("Start time of the request is null, or zero, or a negative value:" + c0Var.u());
            return false;
        }
        if (c0Var.J()) {
            if (!(c0Var.B() >= 0)) {
                aVar.f("Time to complete the request is a negative value:" + c0Var.B());
                return false;
            }
        }
        if (c0Var.L()) {
            if (!(c0Var.D() >= 0)) {
                aVar.f("Time from the start of the request to the start of the response is null or a negative value:" + c0Var.D());
                return false;
            }
        }
        if (!c0Var.K() || c0Var.C() <= 0) {
            aVar.f("Time from the start of the request to the end of the response is null, negative or zero:" + c0Var.C());
            return false;
        }
        if (c0Var.G()) {
            return true;
        }
        aVar.f("Did not receive a HTTP Response Code");
        return false;
    }
}
