package t2;

import android.app.Notification;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Notification f32795d;

    public p(String str, int i4, String str2, Notification notification) {
        this.f32792a = str;
        this.f32793b = i4;
        this.f32794c = str2;
        this.f32795d = notification;
    }

    public final void a(c.c cVar) {
        String str = this.f32792a;
        int i4 = this.f32793b;
        String str2 = this.f32794c;
        c.a aVar = (c.a) cVar;
        aVar.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(c.c.f2922k);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i4);
            parcelObtain.writeString(str2);
            Notification notification = this.f32795d;
            if (notification != null) {
                parcelObtain.writeInt(1);
                notification.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            aVar.f2920a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NotifyTask[packageName:");
        sb2.append(this.f32792a);
        sb2.append(", id:");
        sb2.append(this.f32793b);
        sb2.append(", tag:");
        return l.c.n(sb2, this.f32794c, "]");
    }
}
