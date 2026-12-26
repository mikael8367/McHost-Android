package l0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 implements Parcelable.ClassLoaderCreator {
    public static a1 a(Parcel parcel, ClassLoader classLoader) {
        o0 o0Var;
        if (classLoader == null) {
            classLoader = z0.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i4 = parcel.readInt();
        if (i4 == 0) {
            o0Var = o0.f26390c;
        } else if (i4 == 1) {
            o0Var = o0.f26392e;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException(s.f0.n("Unsupported MutableState policy ", i4, " was restored"));
            }
            o0Var = o0.f26391d;
        }
        return new a1(value, o0Var);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        return new a1[i4];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }
}
