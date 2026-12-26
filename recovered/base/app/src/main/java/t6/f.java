package t6;

import cf.n5;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Callback, kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Call f32841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ug.m f32842b;

    public f(Call call, ug.m mVar) {
        this.f32841a = call;
        this.f32842b = mVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        try {
            this.f32841a.cancel();
        } catch (Throwable unused) {
        }
        return r.f34459a;
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        if (call.I()) {
            return;
        }
        this.f32842b.resumeWith(n5.i(iOException));
    }

    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        this.f32842b.resumeWith(response);
    }
}
