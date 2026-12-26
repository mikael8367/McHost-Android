package b4;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y extends SpannableStringBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f2007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f2008b;

    public y(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f2008b = new ArrayList();
        s5.r.e(cls, "watcherClass cannot be null");
        this.f2007a = cls;
    }

    public final void a() {
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f2008b;
            if (i4 >= arrayList.size()) {
                return;
            }
            ((x) arrayList.get(i4)).f2006b.incrementAndGet();
            i4++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    public final void b() {
        e();
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f2008b;
            if (i4 >= arrayList.size()) {
                return;
            }
            ((x) arrayList.get(i4)).onTextChanged(this, 0, length(), length());
            i4++;
        }
    }

    public final x c(Object obj) {
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f2008b;
            if (i4 >= arrayList.size()) {
                return null;
            }
            x xVar = (x) arrayList.get(i4);
            if (xVar.f2005a == obj) {
                return xVar;
            }
            i4++;
        }
    }

    public final boolean d(Object obj) {
        if (obj != null) {
            return this.f2007a == obj.getClass();
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i4, int i10) {
        super.delete(i4, i10);
        return this;
    }

    public final void e() {
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f2008b;
            if (i4 >= arrayList.size()) {
                return;
            }
            ((x) arrayList.get(i4)).f2006b.decrementAndGet();
            i4++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        x xVarC;
        if (d(obj) && (xVarC = c(obj)) != null) {
            obj = xVarC;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        x xVarC;
        if (d(obj) && (xVarC = c(obj)) != null) {
            obj = xVarC;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        x xVarC;
        if (d(obj) && (xVarC = c(obj)) != null) {
            obj = xVarC;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i4, int i10, Class cls) {
        if (this.f2007a != cls) {
            return super.getSpans(i4, i10, cls);
        }
        x[] xVarArr = (x[]) super.getSpans(i4, i10, x.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, xVarArr.length);
        for (int i11 = 0; i11 < xVarArr.length; i11++) {
            objArr[i11] = xVarArr[i11].f2005a;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i4, CharSequence charSequence) {
        super.insert(i4, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i4, int i10, Class cls) {
        if (cls == null || this.f2007a == cls) {
            cls = x.class;
        }
        return super.nextSpanTransition(i4, i10, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        x xVarC;
        if (d(obj)) {
            xVarC = c(obj);
            if (xVarC != null) {
                obj = xVarC;
            }
        } else {
            xVarC = null;
        }
        super.removeSpan(obj);
        if (xVarC != null) {
            this.f2008b.remove(xVarC);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i4, int i10, CharSequence charSequence) {
        replace(i4, i10, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i4, int i10, int i11) {
        if (d(obj)) {
            x xVar = new x(obj);
            this.f2008b.add(xVar);
            obj = xVar;
        }
        super.setSpan(obj, i4, i10, i11);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i4, int i10) {
        return new y(this.f2007a, this, i4, i10);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i4, int i10) {
        super.delete(i4, i10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i4, CharSequence charSequence) {
        super.insert(i4, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i4, int i10, CharSequence charSequence, int i11, int i12) {
        replace(i4, i10, charSequence, i11, i12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i4, CharSequence charSequence, int i10, int i11) {
        super.insert(i4, charSequence, i10, i11);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i4, int i10, CharSequence charSequence) {
        a();
        super.replace(i4, i10, charSequence);
        e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c10) {
        super.append(c10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i4, CharSequence charSequence, int i10, int i11) {
        super.insert(i4, charSequence, i10, i11);
        return this;
    }

    public y(Class cls, y yVar, int i4, int i10) {
        super(yVar, i4, i10);
        this.f2008b = new ArrayList();
        s5.r.e(cls, "watcherClass cannot be null");
        this.f2007a = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c10) {
        super.append(c10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c10) {
        super.append(c10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i4, int i10, CharSequence charSequence, int i11, int i12) {
        a();
        super.replace(i4, i10, charSequence, i11, i12);
        e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i4, int i10) {
        super.append(charSequence, i4, i10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i4, int i10) {
        super.append(charSequence, i4, i10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i4, int i10) {
        super.append(charSequence, i4, i10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i4) {
        super.append(charSequence, obj, i4);
        return this;
    }
}
