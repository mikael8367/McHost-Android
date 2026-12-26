package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cy extends ea.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7039b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7040c;

    public cy(Context context) {
        super(5);
        this.f7040c = context;
    }

    @Override // ea.l
    public final void v() {
        BitmapDrawable bitmapDrawable;
        boolean zB = false;
        switch (this.f7039b) {
            case 0:
                ey eyVar = (ey) this.f7040c;
                hx hxVar = new hx(eyVar.f7768e, eyVar.f7769f.f274a);
                synchronized (eyVar.f7764a) {
                    try {
                        bc1 bc1Var = u7.k.C.f33318m;
                        bc1.m(eyVar.f7771h, hxVar);
                    } catch (IllegalArgumentException e10) {
                        int i4 = z7.z.f37050b;
                        a8.m.g("Cannot config CSI reporter.", e10);
                    }
                    break;
                }
                return;
            case 1:
                y7.d dVar = (y7.d) this.f7040c;
                n6.a aVar = u7.k.C.f33328w;
                Bitmap bitmap = (Bitmap) ((ConcurrentHashMap) aVar.f28395b).get(Integer.valueOf(dVar.f36528c.K.f33299f));
                if (bitmap != null) {
                    u7.f fVar = dVar.f36528c.K;
                    boolean z2 = fVar.f33297d;
                    float f10 = fVar.f33298e;
                    Activity activity = dVar.f36527b;
                    if (z2 && f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f10 <= 25.0f) {
                        try {
                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), false);
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
                            RenderScript renderScriptCreate = RenderScript.create(activity);
                            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
                            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                            scriptIntrinsicBlurCreate.setRadius(f10);
                            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
                            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
                            bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmapCreateBitmap);
                        } catch (RuntimeException unused) {
                            bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmap);
                        }
                        break;
                    } else {
                        bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmap);
                    }
                    z7.d0.f36977l.post(new u8.j(10, this, bitmapDrawable));
                    return;
                }
                return;
            default:
                try {
                    zB = t7.b.b((Context) this.f7040c);
                    break;
                } catch (IOException | IllegalStateException | v8.g | v8.h e11) {
                    int i10 = z7.z.f37050b;
                    a8.m.d("Fail to get isAdIdFakeForDebugLogging", e11);
                }
                synchronized (a8.j.f298b) {
                    a8.j.f299c = true;
                    a8.j.f300d = zB;
                    break;
                }
                StringBuilder sb2 = new StringBuilder(String.valueOf(zB).length() + 38);
                sb2.append("Update ad debug logging enablement as ");
                sb2.append(zB);
                String string = sb2.toString();
                int i11 = z7.z.f37050b;
                a8.m.f(string);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy(ey eyVar) {
        super(5);
        Objects.requireNonNull(eyVar);
        this.f7040c = eyVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cy(y7.d dVar) {
        super(5);
        this.f7040c = dVar;
    }
}
