package ic;

import android.app.Notification;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.graphics.drawable.IconCompat;
import androidx.work.impl.WorkDatabase_Impl;
import cf.ie;
import cf.ii;
import cf.n5;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.consent_sdk.b7;
import com.google.android.gms.internal.consent_sdk.c7;
import com.google.android.gms.internal.consent_sdk.r0;
import com.google.android.gms.internal.consent_sdk.z2;
import com.google.android.gms.internal.p000firebaseauthapi.d9;
import com.google.android.gms.internal.p000firebaseauthapi.e3;
import com.google.android.gms.internal.p000firebaseauthapi.e9;
import com.google.android.gms.internal.p000firebaseauthapi.g4;
import com.google.android.gms.internal.p000firebaseauthapi.i7;
import com.google.android.gms.internal.p000firebaseauthapi.p0;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.StringReader;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import kotlinx.coroutines.sync.Mutex;
import w3.i0;
import w3.s0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v implements a6.n, Continuation, c7, com.google.android.gms.internal.p000firebaseauthapi.c0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static v f23811f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f23813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f23814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f23815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f23816e;

    public /* synthetic */ v(int i4) {
        this.f23812a = i4;
    }

    public static synchronized v b() {
        try {
            if (f23811f == null) {
                f23811f = new v();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f23811f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object a(cg.c cVar) {
        w3.i iVar;
        v vVar;
        w3.d dVar;
        w3.x xVar = (w3.x) this.f23816e;
        if (cVar instanceof w3.i) {
            iVar = (w3.i) cVar;
            int i4 = iVar.f34575d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                iVar.f34575d = i4 - Integer.MIN_VALUE;
            } else {
                iVar = new w3.i(this, cVar);
            }
        } else {
            iVar = new w3.i(this, cVar);
        }
        Object objF = iVar.f34573b;
        bg.a aVar = bg.a.f2840a;
        int i10 = iVar.f34575d;
        if (i10 == 0) {
            n5.y(objF);
            List list = (List) this.f23815d;
            if (list == null || list.isEmpty()) {
                iVar.f34572a = this;
                iVar.f34575d = 1;
                objF = w3.x.f(xVar, false, iVar);
                if (objF != aVar) {
                    vVar = this;
                    dVar = (w3.d) objF;
                }
            } else {
                i0 i0VarG = xVar.g();
                w3.l lVar = new w3.l(xVar, this, null);
                iVar.f34572a = this;
                iVar.f34575d = 2;
                objF = i0VarG.c(lVar, iVar);
                if (objF != aVar) {
                    vVar = this;
                    dVar = (w3.d) objF;
                }
            }
            return aVar;
        }
        if (i10 == 1) {
            vVar = iVar.f34572a;
            n5.y(objF);
            dVar = (w3.d) objF;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vVar = iVar.f34572a;
            n5.y(objF);
            dVar = (w3.d) objF;
        }
        ((w3.x) vVar.f23816e).f34701h.d(dVar);
        return vf.r.f34459a;
    }

    public boolean c(Context context) {
        if (((Boolean) this.f23815d) == null) {
            this.f23815d = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.f23814c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f23815d).booleanValue();
    }

    public boolean d(Context context) {
        if (((Boolean) this.f23814c) == null) {
            this.f23814c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!((Boolean) this.f23814c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f23814c).booleanValue();
    }

    public Object e(String str) {
        jj.b bVar = new jj.b(new StringReader(str));
        bVar.f25121a = "'string'";
        r4.c0 c0Var = (r4.c0) this.f23816e;
        zi.a aVar = new zi.a(new ij.e(bVar, c0Var), (lj.a) this.f23814c, c0Var);
        ie ieVar = (ie) this.f23815d;
        ieVar.getClass();
        hj.d dVarB = aVar.b();
        if (dVarB == null || hj.i.f23502m.equals(dVarB.f23477a)) {
            return ((aj.c) ieVar.f993b.get(hj.i.f23502m)).b(dVarB);
        }
        HashSet hashSet = ieVar.f996e;
        HashMap map = ieVar.f995d;
        try {
            try {
                Object objA = ieVar.a(dVarB);
                ieVar.b();
                map.clear();
                hashSet.clear();
                return objA;
            } catch (RuntimeException e10) {
                throw e10;
            }
        } catch (Throwable th2) {
            map.clear();
            hashSet.clear();
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public void f(com.google.android.gms.internal.p000firebaseauthapi.y yVar) {
        ((i7) this.f23816e).o(new com.google.android.gms.internal.p000firebaseauthapi.i0((za.c) this.f23814c, ((p0) yVar).f16705b, (String) this.f23813b), (bc0) this.f23815d);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object g(cg.c cVar) throws Throwable {
        s0 s0Var;
        Mutex mutex;
        v vVar;
        Mutex mutex2;
        Throwable th2;
        v vVar2;
        if (cVar instanceof s0) {
            s0Var = (s0) cVar;
            int i4 = s0Var.f34660e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                s0Var.f34660e = i4 - Integer.MIN_VALUE;
            } else {
                s0Var = new s0(this, cVar);
            }
        } else {
            s0Var = new s0(this, cVar);
        }
        Object obj = s0Var.f34658c;
        bg.a aVar = bg.a.f2840a;
        int i10 = s0Var.f34660e;
        vf.r rVar = vf.r.f34459a;
        try {
            if (i10 == 0) {
                n5.y(obj);
                if (((ug.t) this.f23814c).isCompleted()) {
                    return rVar;
                }
                mutex = (dh.b) this.f23813b;
                s0Var.f34656a = this;
                s0Var.f34657b = mutex;
                s0Var.f34660e = 1;
                if (mutex.I(s0Var) != aVar) {
                    vVar = this;
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = s0Var.f34657b;
                vVar2 = s0Var.f34656a;
                try {
                    n5.y(obj);
                    ((ug.t) vVar2.f23814c).G(rVar);
                    mutex2.Q(null);
                    return rVar;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            Mutex mutex3 = s0Var.f34657b;
            vVar = s0Var.f34656a;
            n5.y(obj);
            mutex = mutex3;
            if (((ug.t) vVar.f23814c).isCompleted()) {
                mutex.Q(null);
                return rVar;
            }
            s0Var.f34656a = vVar;
            s0Var.f34657b = mutex;
            s0Var.f34660e = 2;
            if (vVar.a(s0Var) != aVar) {
                mutex2 = mutex;
                vVar2 = vVar;
                ((ug.t) vVar2.f23814c).G(rVar);
                mutex2.Q(null);
                return rVar;
            }
            return aVar;
        } catch (Throwable th4) {
            mutex2 = mutex;
            th2 = th4;
            mutex2.Q(null);
            throw th2;
        }
    }

    public g4 h() throws GeneralSecurityException {
        Integer num = (Integer) this.f23813b;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        }
        if (((e3) this.f23816e) == null) {
            throw new GeneralSecurityException("Variant is not set");
        }
        if (((Integer) this.f23814c) == null) {
            throw new GeneralSecurityException("IV size is not set");
        }
        if (((Integer) this.f23815d) != null) {
            return new g4(num.intValue(), ((Integer) this.f23814c).intValue(), ((Integer) this.f23815d).intValue(), (e3) this.f23816e);
        }
        throw new GeneralSecurityException("Tag size is not set");
    }

    public e9 i() throws GeneralSecurityException {
        Integer num = (Integer) this.f23813b;
        if (num == null) {
            throw new GeneralSecurityException("key size is not set");
        }
        if (((Integer) this.f23814c) == null) {
            throw new GeneralSecurityException("tag size is not set");
        }
        if (((d9) this.f23815d) == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (((e3) this.f23816e) == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.f23813b));
        }
        Integer num2 = (Integer) this.f23814c;
        int iIntValue = num2.intValue();
        d9 d9Var = (d9) this.f23815d;
        if (iIntValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (d9Var == d9.f16327b) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (d9Var == d9.f16328c) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (d9Var == d9.f16329d) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (d9Var == d9.f16330e) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (d9Var != d9.f16331f) {
                throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new e9(((Integer) this.f23813b).intValue(), ((Integer) this.f23814c).intValue(), (e3) this.f23816e, (d9) this.f23815d);
    }

    public we.m j() {
        return new we.m((r0) ((b7) this.f23813b).zzb(), ((com.google.android.gms.internal.consent_sdk.g) this.f23814c).zzb(), (com.google.android.gms.internal.consent_sdk.h) ((b7) this.f23815d).zzb(), (com.google.android.gms.internal.consent_sdk.a0) ((b7) this.f23816e).zzb());
    }

    public void k() {
        this.f23814c = 12;
    }

    public void l(int i4) throws InvalidAlgorithmParameterException {
        if (i4 != 16 && i4 != 24 && i4 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i4)));
        }
        this.f23813b = Integer.valueOf(i4);
    }

    public void m() {
        this.f23815d = 16;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        String str = (String) this.f23813b;
        if (task.isSuccessful()) {
            return task;
        }
        Exception exception = task.getException();
        w8.z.h(exception);
        SparseArray sparseArray = com.google.android.gms.internal.p000firebaseauthapi.t.f16821a;
        if (!(exception instanceof za.h ? ((za.h) exception).f37077b.endsWith("INVALID_RECAPTCHA_TOKEN") : false)) {
            return task;
        }
        if (Log.isLoggable("RecaptchaCallWrapper", 4)) {
            Log.i("RecaptchaCallWrapper", "Invalid token - Refreshing Recaptcha Enterprise config and fetching new token for tenant " + str);
        }
        return ((v7.n) this.f23814c).u(str, Boolean.TRUE, (RecaptchaAction) this.f23815d).continueWithTask((r8.i) this.f23816e);
    }

    public String toString() {
        switch (this.f23812a) {
            case 13:
                return (String) this.f23813b;
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public void zza(String str) {
        ((bc0) this.f23815d).b(ii.g0(str));
    }

    @Override // com.google.android.gms.internal.consent_sdk.d7
    public /* bridge */ /* synthetic */ Object zzb() {
        switch (this.f23812a) {
            case 4:
                return j();
            default:
                return new z2((com.google.android.gms.internal.consent_sdk.h) ((b7) this.f23813b).zzb(), ((c10) this.f23814c).zzb(), (com.google.android.gms.internal.consent_sdk.q) ((b7) this.f23815d).zzb(), (com.google.android.gms.internal.consent_sdk.a0) ((b7) this.f23816e).zzb());
        }
    }

    public /* synthetic */ v(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f23812a = i4;
        this.f23813b = obj;
        this.f23814c = obj2;
        this.f23815d = obj3;
        this.f23816e = obj4;
    }

    public v(i7 i7Var, za.c cVar, String str, bc0 bc0Var) {
        this.f23812a = 6;
        this.f23814c = cVar;
        this.f23813b = str;
        this.f23815d = bc0Var;
        Objects.requireNonNull(i7Var);
        this.f23816e = i7Var;
    }

    public v(WorkDatabase_Impl workDatabase_Impl) {
        this.f23812a = 1;
        this.f23813b = workDatabase_Impl;
        this.f23814c = new a6.c(workDatabase_Impl, 4);
        this.f23815d = new a6.i(workDatabase_Impl, 2);
        this.f23816e = new a6.i(workDatabase_Impl, 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v(t2.n nVar) {
        Bundle bundle;
        int i4;
        ArrayList arrayList;
        Bundle bundle2;
        int i10;
        this.f23812a = 11;
        new ArrayList();
        this.f23816e = new Bundle();
        this.f23815d = nVar;
        Context context = nVar.f32773a;
        ArrayList arrayList2 = nVar.f32791t;
        ArrayList arrayList3 = nVar.f32775c;
        ArrayList arrayList4 = nVar.f32776d;
        this.f23813b = context;
        Notification.Builder builder = new Notification.Builder(context, nVar.f32788q);
        this.f23814c = builder;
        Notification notification = nVar.f32790s;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(nVar.f32777e).setContentText(nVar.f32778f).setContentInfo(null).setContentIntent(nVar.f32779g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(nVar.f32781i).setProgress(0, 0, false);
        IconCompat iconCompat = nVar.f32780h;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.e(context));
        builder.setSubText(null).setUsesChronometer(false).setPriority(nVar.j);
        ArrayList arrayList5 = nVar.f32774b;
        int size = arrayList5.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList5.get(i11);
            i11++;
            t2.h hVar = (t2.h) obj;
            int i12 = Build.VERSION.SDK_INT;
            if (hVar.f32763b == null && (i10 = hVar.f32766e) != 0) {
                hVar.f32763b = IconCompat.a(i10);
            }
            IconCompat iconCompat2 = hVar.f32763b;
            boolean z2 = hVar.f32764c;
            Bundle bundle3 = hVar.f32762a;
            ArrayList arrayList6 = arrayList5;
            ArrayList arrayList7 = arrayList3;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompat2 != null ? iconCompat2.e(context2) : context2, hVar.f32767f, hVar.f32768g);
            if (bundle3 != null) {
                bundle2 = new Bundle(bundle3);
            } else {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android.support.allowGeneratedReplies", z2);
            builder2.setAllowGeneratedReplies(z2);
            bundle2.putInt("android.support.action.semanticAction", 0);
            if (i12 >= 28) {
                a3.e.p(builder2);
            }
            if (i12 >= 29) {
                t2.c.e(builder2);
            }
            if (i12 >= 31) {
                t2.o.b(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", hVar.f32765d);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.f23814c).addAction(builder2.build());
            arrayList5 = arrayList6;
            arrayList3 = arrayList7;
            context2 = null;
        }
        ArrayList arrayList8 = arrayList3;
        Bundle bundle4 = nVar.f32785n;
        if (bundle4 != null) {
            ((Bundle) this.f23816e).putAll(bundle4);
        }
        int i13 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f23814c).setShowWhen(nVar.f32782k);
        ((Notification.Builder) this.f23814c).setLocalOnly(nVar.f32784m);
        ((Notification.Builder) this.f23814c).setGroup(null);
        ((Notification.Builder) this.f23814c).setSortKey(null);
        ((Notification.Builder) this.f23814c).setGroupSummary(false);
        ((Notification.Builder) this.f23814c).setCategory(null);
        ((Notification.Builder) this.f23814c).setColor(nVar.f32786o);
        ((Notification.Builder) this.f23814c).setVisibility(nVar.f32787p);
        ((Notification.Builder) this.f23814c).setPublicVersion(null);
        ((Notification.Builder) this.f23814c).setSound(notification.sound, notification.audioAttributes);
        if (i13 < 28) {
            if (arrayList8 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList8.size());
                Iterator it = arrayList8.iterator();
                if (it.hasNext()) {
                    throw s.f0.l(it);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    q.f fVar = new q.f(arrayList2.size() + arrayList.size());
                    fVar.addAll(arrayList);
                    fVar.addAll(arrayList2);
                    arrayList2 = new ArrayList(fVar);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i14 = 0;
            while (i14 < size2) {
                Object obj2 = arrayList2.get(i14);
                i14++;
                ((Notification.Builder) this.f23814c).addPerson((String) obj2);
            }
        }
        if (arrayList4.size() > 0) {
            if (nVar.f32785n == null) {
                nVar.f32785n = new Bundle();
            }
            Bundle bundle5 = nVar.f32785n.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            for (int i15 = 0; i15 < arrayList4.size(); i15++) {
                String string = Integer.toString(i15);
                t2.h hVar2 = (t2.h) arrayList4.get(i15);
                Bundle bundle8 = new Bundle();
                if (hVar2.f32763b == null && (i4 = hVar2.f32766e) != 0) {
                    hVar2.f32763b = IconCompat.a(i4);
                }
                IconCompat iconCompat3 = hVar2.f32763b;
                Bundle bundle9 = hVar2.f32762a;
                bundle8.putInt("icon", iconCompat3 != null ? iconCompat3.b() : 0);
                bundle8.putCharSequence("title", hVar2.f32767f);
                bundle8.putParcelable("actionIntent", hVar2.f32768g);
                if (bundle9 != null) {
                    bundle = new Bundle(bundle9);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", hVar2.f32764c);
                bundle8.putBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS, bundle);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", hVar2.f32765d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(string, bundle8);
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (nVar.f32785n == null) {
                nVar.f32785n = new Bundle();
            }
            nVar.f32785n.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.f23816e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i16 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f23814c).setExtras(nVar.f32785n);
        ((Notification.Builder) this.f23814c).setRemoteInputHistory(null);
        ((Notification.Builder) this.f23814c).setBadgeIconType(0);
        ((Notification.Builder) this.f23814c).setSettingsText(null);
        ((Notification.Builder) this.f23814c).setShortcutId(null);
        ((Notification.Builder) this.f23814c).setTimeoutAfter(0L);
        ((Notification.Builder) this.f23814c).setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(nVar.f32788q)) {
            ((Notification.Builder) this.f23814c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i16 >= 28) {
            Iterator it2 = arrayList8.iterator();
            if (it2.hasNext()) {
                throw s.f0.l(it2);
            }
        }
        if (i16 >= 29) {
            t2.c.c((Notification.Builder) this.f23814c, nVar.f32789r);
            t2.c.d((Notification.Builder) this.f23814c);
        }
    }

    public v(Typeface typeface, c4.b bVar) {
        int i4;
        int i10;
        int i11;
        int i12;
        this.f23812a = 3;
        this.f23816e = typeface;
        this.f23813b = bVar;
        this.f23815d = new b4.w(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i13 = iA + bVar.f2963a;
            i4 = ((ByteBuffer) bVar.f2966d).getInt(((ByteBuffer) bVar.f2966d).getInt(i13) + i13);
        } else {
            i4 = 0;
        }
        this.f23814c = new char[i4 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i14 = iA2 + bVar.f2963a;
            i10 = ((ByteBuffer) bVar.f2966d).getInt(((ByteBuffer) bVar.f2966d).getInt(i14) + i14);
        } else {
            i10 = 0;
        }
        for (int i15 = 0; i15 < i10; i15++) {
            b4.z zVar = new b4.z(this, i15);
            c4.a aVarB = zVar.b();
            int iA3 = aVarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) aVarB.f2966d).getInt(iA3 + aVarB.f2963a) : 0, (char[]) this.f23814c, i15 * 2);
            c4.a aVarB2 = zVar.b();
            int iA4 = aVarB2.a(16);
            if (iA4 != 0) {
                int i16 = iA4 + aVarB2.f2963a;
                i11 = ((ByteBuffer) aVarB2.f2966d).getInt(((ByteBuffer) aVarB2.f2966d).getInt(i16) + i16);
            } else {
                i11 = 0;
            }
            if (i11 > 0) {
                b4.w wVar = (b4.w) this.f23815d;
                c4.a aVarB3 = zVar.b();
                int iA5 = aVarB3.a(16);
                if (iA5 != 0) {
                    int i17 = iA5 + aVarB3.f2963a;
                    i12 = ((ByteBuffer) aVarB3.f2966d).getInt(((ByteBuffer) aVarB3.f2966d).getInt(i17) + i17);
                } else {
                    i12 = 0;
                }
                wVar.a(zVar, 0, i12 - 1);
            } else {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
        }
    }

    public v(ie ieVar) {
        this.f23812a = 13;
        kj.c cVar = new kj.c();
        kj.e eVar = new kj.e(3);
        HashMap map = cVar.f26102a;
        map.put(String.class, eVar);
        map.put(Boolean.class, new zb.d(28));
        map.put(Character.class, new kj.e(3));
        map.put(UUID.class, new kj.d(4));
        map.put(byte[].class, new oc.b(29));
        kj.e eVar2 = new kj.e(2);
        map.put(short[].class, eVar2);
        map.put(int[].class, eVar2);
        map.put(long[].class, eVar2);
        map.put(float[].class, eVar2);
        map.put(double[].class, eVar2);
        map.put(char[].class, eVar2);
        map.put(boolean[].class, eVar2);
        kj.d dVar = new kj.d(2);
        LinkedHashMap linkedHashMap = cVar.f26103b;
        linkedHashMap.put(Number.class, dVar);
        linkedHashMap.put(List.class, new kj.d(1));
        linkedHashMap.put(Map.class, new kj.e(1));
        linkedHashMap.put(Set.class, new kj.d(3));
        linkedHashMap.put(Iterator.class, new kj.e(0));
        linkedHashMap.put(new Object[0].getClass(), new oc.b(28));
        linkedHashMap.put(Date.class, new zb.d(29));
        linkedHashMap.put(Enum.class, new kj.d(0));
        linkedHashMap.put(Calendar.class, new zb.d(29));
        new HashMap();
        xi.b bVar = xi.b.PLAIN;
        cVar.f26104c = bVar;
        cVar.f26105d = xi.a.AUTO;
        Map map2 = Collections.EMPTY_MAP;
        map.put(null, new zb.d(27));
        xi.a aVar = cVar.f26105d;
        if (aVar != null) {
            xi.b bVar2 = cVar.f26104c;
            bVar = bVar2 != null ? bVar2 : bVar;
            if (cVar.f26106e == null) {
                cVar.f26106e = new zb.d();
            }
            cVar.f26106e.getClass();
            r4.c0 c0Var = ieVar.f1003m;
            lj.a aVar2 = new lj.a();
            aVar2.f27858a = new HashMap();
            aVar2.a(hj.i.f23501l, lj.a.f27850b, "yYnNtTfFoO", 10);
            aVar2.a(hj.i.f23499i, lj.a.f27852d, "-+0123456789", 1024);
            aVar2.a(hj.i.j, lj.a.f27851c, "-+0123456789.", 1024);
            aVar2.a(hj.i.f23494d, lj.a.f27853e, "<", 10);
            hj.i iVar = hj.i.f23502m;
            aVar2.a(iVar, lj.a.f27854f, "~nN\u0000", 10);
            aVar2.a(iVar, lj.a.f27855g, null, 10);
            aVar2.a(hj.i.f23500k, lj.a.f27856h, "0123456789", 50);
            aVar2.a(hj.i.f23493c, lj.a.f27857i, "!&*", 10);
            if (c0Var != null) {
                if (!ieVar.f1000i) {
                    if (cVar.f26106e == null) {
                        cVar.f26106e = new zb.d();
                    }
                    ieVar.f999h = cVar.f26106e;
                    ieVar.f1000i = true;
                    Iterator it = ieVar.f1002l.values().iterator();
                    while (it.hasNext()) {
                        ((xi.d) it.next()).getClass();
                    }
                } else if (!cVar.f26107f) {
                    if (ieVar.f999h == null) {
                        ieVar.f999h = new zb.d();
                    }
                    cVar.f26106e = ieVar.f999h;
                    cVar.f26107f = true;
                    Iterator it2 = map2.values().iterator();
                    while (it2.hasNext()) {
                        ((xi.d) it2.next()).getClass();
                    }
                }
                this.f23815d = ieVar;
                ieVar.j = c0Var.f31304a;
                ieVar.f1001k = true;
                cVar.f26105d = aVar;
                cVar.f26104c = bVar;
                if (cVar.f26106e == null) {
                    cVar.f26106e = new zb.d();
                }
                cVar.f26106e.getClass();
                this.f23816e = c0Var;
                this.f23814c = aVar2;
                this.f23813b = "Yaml:" + System.identityHashCode(this);
                return;
            }
            throw new NullPointerException("LoaderOptions must be provided");
        }
        throw new NullPointerException("Use FlowStyle enum.");
    }

    public v() {
        this.f23812a = 0;
        this.f23813b = null;
        this.f23814c = null;
        this.f23815d = null;
        this.f23816e = new ArrayDeque();
    }

    public v(w3.x xVar, List list) {
        this.f23812a = 12;
        this.f23816e = xVar;
        this.f23813b = new dh.b();
        this.f23814c = ug.e0.a();
        this.f23815d = wf.m.N0(list);
    }
}
