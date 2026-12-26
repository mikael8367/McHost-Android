package d;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.room.h0;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f18901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wf.k f18902b = new wf.k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f18903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f18904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f18905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18907g;

    public a0(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallbackA;
        this.f18901a = runnable;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33) {
            if (i4 >= 34) {
                onBackInvokedCallbackA = x.f18956a.a(new s(this, 0), new s(this, 1), new t(this, 0), new t(this, 1));
            } else {
                onBackInvokedCallbackA = v.f18951a.a(new t(this, 2));
            }
            this.f18904d = onBackInvokedCallbackA;
        }
    }

    public final void a(androidx.lifecycle.v owner, r onBackPressedCallback) {
        kotlin.jvm.internal.m.f(owner, "owner");
        kotlin.jvm.internal.m.f(onBackPressedCallback, "onBackPressedCallback");
        androidx.lifecycle.p lifecycle = owner.getLifecycle();
        if (lifecycle.b() == androidx.lifecycle.o.f1478a) {
            return;
        }
        onBackPressedCallback.f18943b.add(new y(this, lifecycle, onBackPressedCallback));
        e();
        onBackPressedCallback.f18944c = new h0(0, this, a0.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 1);
    }

    public final void b() {
        Object objPrevious;
        if (this.f18903c == null) {
            wf.k kVar = this.f18902b;
            ListIterator<E> listIterator = kVar.listIterator(kVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((r) objPrevious).f18942a);
        }
        this.f18903c = null;
    }

    public final void c() {
        Object objPrevious;
        r rVar = this.f18903c;
        if (rVar == null) {
            wf.k kVar = this.f18902b;
            ListIterator listIterator = kVar.listIterator(kVar.a());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((r) objPrevious).f18942a);
            rVar = (r) objPrevious;
        }
        this.f18903c = null;
        if (rVar != null) {
            rVar.a();
        } else {
            this.f18901a.run();
        }
    }

    public final void d(boolean z2) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f18905e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.f18904d) == null) {
            return;
        }
        v vVar = v.f18951a;
        if (z2 && !this.f18906f) {
            vVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f18906f = true;
        } else {
            if (z2 || !this.f18906f) {
                return;
            }
            vVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f18906f = false;
        }
    }

    public final void e() {
        boolean z2 = this.f18907g;
        boolean z8 = false;
        wf.k kVar = this.f18902b;
        if (kVar == null || !kVar.isEmpty()) {
            Iterator<E> it = kVar.iterator();
            while (it.hasNext()) {
                if (((r) it.next()).f18942a) {
                    z8 = true;
                    break;
                }
            }
        }
        this.f18907g = z8;
        if (z8 == z2 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        d(z8);
    }
}
