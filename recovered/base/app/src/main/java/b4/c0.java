package b4;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1951a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Spannable f1952b;

    public c0(Spannable spannable) {
        this.f1952b = spannable;
    }

    public final void a() {
        Spannable spannable = this.f1952b;
        if (!this.f1951a) {
            if ((Build.VERSION.SDK_INT < 28 ? new oc.b(6) : new b0(6)).m(spannable)) {
                this.f1952b = new SpannableString(spannable);
            }
        }
        this.f1951a = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i4) {
        return this.f1952b.charAt(i4);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f1952b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f1952b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f1952b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f1952b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f1952b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i4, int i10, Class cls) {
        return this.f1952b.getSpans(i4, i10, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f1952b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i4, int i10, Class cls) {
        return this.f1952b.nextSpanTransition(i4, i10, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f1952b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i4, int i10, int i11) {
        a();
        this.f1952b.setSpan(obj, i4, i10, i11);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i4, int i10) {
        return this.f1952b.subSequence(i4, i10);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f1952b.toString();
    }
}
