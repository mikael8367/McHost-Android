package se;

import android.content.Intent;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f32126b;

    public /* synthetic */ g(j jVar, int i4) {
        this.f32125a = i4;
        this.f32126b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f32125a;
        j jVar = this.f32126b;
        switch (i4) {
            case 0:
                Log.d("j", "Finishing due to inactivity");
                jVar.f32130a.finish();
                break;
            default:
                Intent intent = new Intent("com.google.zxing.client.android.SCAN");
                intent.putExtra("TIMEOUT", true);
                jVar.f32130a.setResult(0, intent);
                jVar.a();
                break;
        }
    }
}
