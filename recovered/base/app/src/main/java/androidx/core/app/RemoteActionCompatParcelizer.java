package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import o5.a;
import o5.b;
import o5.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarG = remoteActionCompat.f1226a;
        boolean z2 = true;
        if (aVar.e(1)) {
            cVarG = aVar.g();
        }
        remoteActionCompat.f1226a = (IconCompat) cVarG;
        CharSequence charSequence = remoteActionCompat.f1227b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f28544e);
        }
        remoteActionCompat.f1227b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f1228c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f28544e);
        }
        remoteActionCompat.f1228c = charSequence2;
        remoteActionCompat.f1229d = (PendingIntent) aVar.f(remoteActionCompat.f1229d, 4);
        boolean z8 = remoteActionCompat.f1230e;
        if (aVar.e(5)) {
            z8 = ((b) aVar).f28544e.readInt() != 0;
        }
        remoteActionCompat.f1230e = z8;
        boolean z10 = remoteActionCompat.f1231f;
        if (!aVar.e(6)) {
            z2 = z10;
        } else if (((b) aVar).f28544e.readInt() == 0) {
            z2 = false;
        }
        remoteActionCompat.f1231f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f1226a;
        aVar.h(1);
        aVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1227b;
        aVar.h(2);
        Parcel parcel = ((b) aVar).f28544e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f1228c;
        aVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f1229d;
        aVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z2 = remoteActionCompat.f1230e;
        aVar.h(5);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z8 = remoteActionCompat.f1231f;
        aVar.h(6);
        parcel.writeInt(z8 ? 1 : 0);
    }
}
