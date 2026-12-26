package d4;

import android.text.Editable;
import b4.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f19383a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f19384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f19385c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f19385c;
        return cls != null ? new y(cls, charSequence) : super.newEditable(charSequence);
    }
}
