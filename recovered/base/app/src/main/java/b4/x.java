package b4;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements TextWatcher, SpanWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f2006b = new AtomicInteger(0);

    public x(Object obj) {
        this.f2005a = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f2005a).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i4, int i10, int i11) {
        ((TextWatcher) this.f2005a).beforeTextChanged(charSequence, i4, i10, i11);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i4, int i10) {
        if (this.f2006b.get() <= 0 || !(obj instanceof a0)) {
            ((SpanWatcher) this.f2005a).onSpanAdded(spannable, obj, i4, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001c A[PHI: r11
      0x001c: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:8:0x0011, B:12:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i4, int i10, int i11, int i12) {
        int i13;
        int i14;
        if (this.f2006b.get() <= 0 || !(obj instanceof a0)) {
            if (Build.VERSION.SDK_INT >= 28) {
                i13 = i4;
                i14 = i11;
            } else {
                if (i4 > i10) {
                    i4 = 0;
                }
                if (i11 > i12) {
                    i13 = i4;
                    i14 = 0;
                } else {
                    i13 = i4;
                    i14 = i11;
                }
            }
            ((SpanWatcher) this.f2005a).onSpanChanged(spannable, obj, i13, i10, i14, i12);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i4, int i10) {
        if (this.f2006b.get() <= 0 || !(obj instanceof a0)) {
            ((SpanWatcher) this.f2005a).onSpanRemoved(spannable, obj, i4, i10);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i4, int i10, int i11) {
        ((TextWatcher) this.f2005a).onTextChanged(charSequence, i4, i10, i11);
    }
}
