package j6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import cf.nh;
import g6.p;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p6.m f24843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f24844c;

    public /* synthetic */ c(Object obj, p6.m mVar, int i4) {
        this.f24842a = i4;
        this.f24844c = obj;
        this.f24843b = mVar;
    }

    @Override // j6.g
    public final Object a(ag.c cVar) {
        int i4 = this.f24842a;
        Object obj = this.f24844c;
        p6.m mVar = this.f24843b;
        switch (i4) {
            case 0:
                return new d(new BitmapDrawable(mVar.f29703a.getResources(), (Bitmap) obj), false, g6.f.f22071b);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                try {
                    ph.h hVar = new ph.h();
                    hVar.write(byteBuffer);
                    byteBuffer.position(0);
                    Context context = mVar.f29703a;
                    return new m(new p(hVar, null), null, g6.f.f22071b);
                } catch (Throwable th2) {
                    byteBuffer.position(0);
                    throw th2;
                }
            default:
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config[] configArr = t6.e.f32838a;
                boolean z2 = (bitmapDrawable instanceof VectorDrawable) || (bitmapDrawable instanceof n5.a);
                if (z2) {
                    bitmapDrawable = new BitmapDrawable(mVar.f29703a.getResources(), nh.c(bitmapDrawable, mVar.f29704b, mVar.f29706d, mVar.f29707e, mVar.f29708f));
                }
                return new d(bitmapDrawable, z2, g6.f.f22071b);
        }
    }
}
