package t1;

import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import cf.hj;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f32520a = new b0();

    public static void a(e0 e0Var, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        y1.n nVar;
        kg.c cVar;
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            int i10 = i4 + 1;
            long jKeyAt = longSparseArray.keyAt(i4);
            ViewTranslationResponse viewTranslationResponseF = df.a.f(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseF != null && (value = viewTranslationResponseF.getValue("android:text")) != null && (text = value.getText()) != null) {
                int[] iArr = e0.f32552m0;
                z1 z1Var = (z1) e0Var.o().get(Integer.valueOf((int) jKeyAt));
                if (z1Var != null && (nVar = z1Var.f32758a) != null) {
                    Object obj = nVar.f36429d.f36422a.get(y1.i.f36406i);
                    if (obj == null) {
                        obj = null;
                    }
                    y1.a aVar = (y1.a) obj;
                    if (aVar != null && (cVar = (kg.c) aVar.f36388b) != null) {
                    }
                }
            }
            i4 = i10;
        }
    }

    public final void b(e0 e0Var, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        y1.n nVar;
        for (long j : jArr) {
            int[] iArr2 = e0.f32552m0;
            z1 z1Var = (z1) e0Var.o().get(Integer.valueOf((int) j));
            if (z1Var != null && (nVar = z1Var.f32758a) != null) {
                df.a.i();
                ViewTranslationRequest.Builder builderD = df.a.d(e0Var.f32556d.getAutofillId(), nVar.f36432g);
                Object obj = nVar.f36429d.f36422a.get(y1.q.f36459u);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                String strG = list != null ? hj.g(list, "\n", null, 62) : null;
                if (strG != null) {
                    builderD.setValue("android:text", TranslationRequestValue.forText(new a2.g(6, strG, null)));
                    consumer.accept(builderD.build());
                }
            }
        }
    }

    public final void c(e0 e0Var, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (kotlin.jvm.internal.m.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            a(e0Var, longSparseArray);
        } else {
            e0Var.f32556d.post(new pc.b(6, e0Var, longSparseArray));
        }
    }
}
