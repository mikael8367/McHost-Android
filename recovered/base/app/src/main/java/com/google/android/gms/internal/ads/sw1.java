package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDescriptor;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sw1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r71 f12954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final sw1 f12955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r71 f12956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final w71 f12957h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f12958a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v61 f12960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v61 f12961d;

    static {
        r71 r71VarJ = v61.j(12);
        f12954e = r71VarJ;
        f12955f = new sw1(v61.j(rw1.f12547d), r71VarJ, r71.f12346e);
        Object[] objArr = {2, 5, 6};
        r41.o(objArr, 3);
        f12956g = v61.p(objArr, 3);
        ob obVar = new ob(4);
        obVar.f(5, 6);
        obVar.f(17, 6);
        obVar.f(7, 6);
        obVar.f(30, 10);
        obVar.f(18, 6);
        obVar.f(6, 8);
        obVar.f(8, 8);
        obVar.f(14, 8);
        f12957h = obVar.p(true);
    }

    public sw1(r71 r71Var, v61 v61Var, List list) {
        for (int i4 = 0; i4 < r71Var.f12348d; i4++) {
            rw1 rw1Var = (rw1) r71Var.get(i4);
            this.f12958a.put(rw1Var.f12548a, rw1Var);
        }
        int iMax = 0;
        for (int i10 = 0; i10 < this.f12958a.size(); i10++) {
            iMax = Math.max(iMax, ((rw1) this.f12958a.valueAt(i10)).f12549b);
        }
        this.f12959b = iMax;
        this.f12960c = v61.n(v61Var);
        this.f12961d = v61.n(list);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x01c5 A[PHI: r2 r21
      0x01c5: PHI (r2v5 com.google.android.gms.internal.ads.v61) = 
      (r2v4 com.google.android.gms.internal.ads.v61)
      (r2v6 com.google.android.gms.internal.ads.v61)
      (r2v8 com.google.android.gms.internal.ads.v61)
     binds: [B:140:0x01f2, B:128:0x01d2, B:123:0x01c2] A[DONT_GENERATE, DONT_INLINE]
      0x01c5: PHI (r21v4 int) = (r21v3 int), (r21v6 int), (r21v8 int) binds: [B:140:0x01f2, B:128:0x01d2, B:123:0x01c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:130:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:224:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:226:0x0401  */
    public static sw1 a(Context context, Intent intent, a60 a60Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioDeviceInfo audioDeviceInfo2;
        int i4;
        int i10;
        int i11;
        v61 v61VarJ;
        AudioDeviceInfo[] devices;
        int i12;
        int i13;
        int type;
        v61 v61VarA;
        int i14;
        int i15;
        int speakerLayoutChannelMask;
        int i16 = 2;
        AudioManager audioManagerF = iz.f(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo2 = null;
            if (Build.VERSION.SDK_INT >= 33) {
                List audioDevicesForAttributes = audioManagerF.getAudioDevicesForAttributes(a60Var.a());
                if (!audioDevicesForAttributes.isEmpty()) {
                    audioDeviceInfo2 = (AudioDeviceInfo) audioDevicesForAttributes.get(0);
                }
            }
        } else {
            audioDeviceInfo2 = audioDeviceInfo;
        }
        int i17 = 3;
        if (audioDeviceInfo2 != null) {
            v61VarJ = dy1.f7464a;
            if (xm1.c(audioDeviceInfo2.getType())) {
                i4 = 2;
                i10 = 0;
                i11 = 4;
            } else {
                i10 = 0;
                if (audioDeviceInfo2.getType() != 1) {
                    if (audioDeviceInfo2.getType() == 2) {
                        i11 = 4;
                        if (Build.VERSION.SDK_INT < 36 || (speakerLayoutChannelMask = audioDeviceInfo2.getSpeakerLayoutChannelMask()) == 0 || speakerLayoutChannelMask == 1) {
                            yv0.A("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                        } else {
                            v61VarJ = v61.j(Integer.valueOf(speakerLayoutChannelMask));
                        }
                    } else {
                        i11 = 4;
                        int i18 = Build.VERSION.SDK_INT;
                        if (i18 >= 31 && audioDeviceInfo2.getType() == 10) {
                            v61 v61VarA2 = dy1.a(audioDeviceInfo2);
                            if (v61VarA2.isEmpty()) {
                                v61VarA2 = ue1.a(audioDeviceInfo2.getAudioDescriptors());
                                if (!v61VarA2.isEmpty()) {
                                }
                            }
                            i4 = 2;
                            v61VarJ = v61VarA2;
                        } else if (i18 >= 31) {
                            int type2 = audioDeviceInfo2.getType();
                            if (i18 < 31 || type2 != 29) {
                                i4 = 2;
                                if (i18 >= 31 && ((type = audioDeviceInfo2.getType()) == 11 || type == 12 || (i18 >= 31 && type == 22))) {
                                    v61VarA = dy1.a(audioDeviceInfo2);
                                    if (!v61VarA.isEmpty()) {
                                        v61VarJ = v61VarA;
                                    }
                                }
                            } else {
                                v61 v61VarA3 = dy1.a(audioDeviceInfo2);
                                if (v61VarA3.isEmpty()) {
                                    List audioDescriptors = audioDeviceInfo2.getAudioDescriptors();
                                    if (i18 >= 34) {
                                        if (i18 < 34 || audioDescriptors == null) {
                                            i4 = 2;
                                            v61VarA = r71.f12346e;
                                        } else {
                                            ArrayList arrayList = new ArrayList();
                                            Iterator it = audioDescriptors.iterator();
                                            while (it.hasNext()) {
                                                AudioDescriptor audioDescriptorE = ow1.e(it.next());
                                                if (audioDescriptorE.getStandard() == i16) {
                                                    byte[] descriptor = audioDescriptorE.getDescriptor();
                                                    int length = descriptor.length;
                                                    if (length != i17) {
                                                        i14 = i16;
                                                        a4.a.s(new StringBuilder(String.valueOf(length).length() + 21), "Invalid SADB length: ", length, "AudioDescriptorUtil");
                                                    } else {
                                                        i14 = i16;
                                                        if (Build.VERSION.SDK_INT >= 34) {
                                                            byte b10 = descriptor[0];
                                                            int i19 = 1 != (b10 & 1) ? 0 : 12;
                                                            if ((b10 & 2) != 0) {
                                                                i19 |= 32;
                                                            }
                                                            if ((b10 & 4) != 0) {
                                                                i19 |= 16;
                                                            }
                                                            if ((b10 & 8) != 0) {
                                                                i19 |= 192;
                                                            }
                                                            if ((b10 & 16) != 0) {
                                                                i19 |= 1024;
                                                            }
                                                            if ((b10 & 32) != 0) {
                                                                i19 |= 768;
                                                            }
                                                            if ((b10 & 128) != 0) {
                                                                i19 |= 201326592;
                                                            }
                                                            byte b11 = descriptor[1];
                                                            if ((b11 & 1) != 0) {
                                                                i19 |= 81920;
                                                            }
                                                            if ((b11 & 2) != 0) {
                                                                i19 |= 8192;
                                                            }
                                                            if ((b11 & 4) != 0) {
                                                                i19 |= 32768;
                                                            }
                                                            if ((b11 & 8) != 0) {
                                                                i19 |= 6144;
                                                            }
                                                            if ((b11 & 16) != 0) {
                                                                i19 |= 33554432;
                                                            }
                                                            if ((b11 & 32) != 0) {
                                                                i19 |= 262144;
                                                            }
                                                            if ((b11 & 64) != 0) {
                                                                i19 |= 6144;
                                                            }
                                                            if ((b11 & 128) != 0) {
                                                                i19 |= 3145728;
                                                            }
                                                            byte b12 = descriptor[i14];
                                                            if ((b12 & 1) != 0) {
                                                                i19 |= 655360;
                                                            }
                                                            if ((b12 & 2) != 0) {
                                                                i19 |= 8388608;
                                                            }
                                                            i15 = (b12 & 4) != 0 ? 20971520 | i19 : i19;
                                                        } else {
                                                            i15 = 0;
                                                        }
                                                        arrayList.add(Integer.valueOf(i15));
                                                    }
                                                    i16 = i14;
                                                    i17 = 3;
                                                }
                                            }
                                            i4 = i16;
                                            arrayList.sort(d.N);
                                            v61VarA = v61.n(arrayList);
                                        }
                                        if (!v61VarA.isEmpty()) {
                                            v61VarJ = v61VarA;
                                        }
                                    } else {
                                        i4 = 2;
                                    }
                                    v61VarA = ue1.a(audioDescriptors);
                                    if (!v61VarA.isEmpty()) {
                                        v61VarJ = v61VarA;
                                    }
                                } else {
                                    i4 = 2;
                                    v61VarJ = v61VarA3;
                                }
                            }
                        } else {
                            i4 = 2;
                            if (i18 >= 31) {
                                v61VarA = dy1.a(audioDeviceInfo2);
                                if (!v61VarA.isEmpty()) {
                                    v61VarJ = v61VarA;
                                }
                            }
                        }
                    }
                    i4 = 2;
                } else {
                    i4 = 2;
                    i11 = 4;
                    v61VarJ = v61.j(4);
                }
            }
        } else {
            i4 = 2;
            i10 = 0;
            i11 = 4;
            v61VarJ = f12954e;
        }
        v61 v61Var = v61VarJ;
        int i20 = Build.VERSION.SDK_INT;
        w71 w71Var = f12957h;
        if (i20 >= 33 && (zr0.j(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            List directProfilesForAttributes = audioManagerF.getDirectProfilesForAttributes(a60Var.a());
            HashMap map = new HashMap();
            map.put(2, new HashSet(bp1.T(12)));
            for (int i21 = i10; i21 < directProfilesForAttributes.size(); i21++) {
                AudioProfile audioProfileF = ow1.f(directProfilesForAttributes.get(i21));
                if (audioProfileF.getEncapsulationType() != 1) {
                    int format = audioProfileF.getFormat();
                    if (zr0.d(format) || w71Var.containsKey(Integer.valueOf(format))) {
                        Integer numValueOf = Integer.valueOf(format);
                        if (map.containsKey(numValueOf)) {
                            Set set = (Set) map.get(numValueOf);
                            set.getClass();
                            set.addAll(bp1.T(audioProfileF.getChannelMasks()));
                        } else {
                            map.put(numValueOf, new HashSet(bp1.T(audioProfileF.getChannelMasks())));
                        }
                    }
                }
            }
            s61 s61Var = v61.f13811b;
            int i22 = i11;
            r41.w(i22, "initialCapacity");
            Object[] objArrCopyOf = new Object[i22];
            int i23 = i10;
            for (Map.Entry entry : map.entrySet()) {
                rw1 rw1Var = new rw1(((Integer) entry.getKey()).intValue(), (Set) entry.getValue());
                int length2 = objArrCopyOf.length;
                int i24 = i23 + 1;
                int iD = p61.d(length2, i24);
                if (iD > length2) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
                }
                objArrCopyOf[i23] = rw1Var;
                i23 = i24;
            }
            return new sw1(v61.p(objArrCopyOf, i23), v61Var, list);
        }
        if (audioDeviceInfo2 == null) {
            devices = audioManagerF.getDevices(i4);
        } else {
            devices = new AudioDeviceInfo[1];
            devices[i10] = audioDeviceInfo2;
        }
        int length3 = devices.length;
        for (int i25 = i10; i25 < length3; i25++) {
            if (xm1.c(devices[i25].getType())) {
                return new sw1(v61.j(rw1.f12547d), v61Var, list);
            }
        }
        a71 a71Var = new a71(4);
        a71Var.f(2);
        if (Build.VERSION.SDK_INT < 29 || !(zr0.j(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            ContentResolver contentResolver = context.getContentResolver();
            boolean z2 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
            if (z2) {
                i12 = 0;
                if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    a71Var.g(f12956g);
                }
            } else {
                String str = Build.MANUFACTURER;
                if (str.equals("Amazon") || str.equals("Xiaomi")) {
                    i12 = 0;
                    if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                        a71Var.g(f12956g);
                    }
                } else {
                    i12 = 0;
                }
            }
            if (intent == null || z2 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", i12) != 1) {
                return new sw1(c(bp1.R(a71Var.h()), 10), v61Var, list);
            }
            int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
            if (intArrayExtra != null) {
                a71Var.g(bp1.T(intArrayExtra));
            }
            return new sw1(c(bp1.R(a71Var.h()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), v61Var, list);
        }
        s61 s61Var2 = v61.f13811b;
        r61 r61Var = new r61(4);
        e81 e81VarA = new u71(w71Var, new v71(w71Var.f14131b, i10, w71Var.f14132c)).a();
        while (true) {
            o51 o51Var = (o51) e81VarA;
            if (!o51Var.hasNext()) {
                r61Var.a(2);
                a71Var.g(r61Var.f());
                return new sw1(c(bp1.R(a71Var.h()), 10), v61Var, list);
            }
            Integer num = (Integer) o51Var.next();
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 2:
                case 3:
                    i13 = 3;
                    break;
                case 4:
                case 5:
                case 6:
                    i13 = 21;
                    break;
                case 7:
                case 8:
                    i13 = 23;
                    break;
                case 9:
                case 10:
                case 11:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                    i13 = 28;
                    break;
                case 13:
                case 19:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                default:
                    i13 = Integer.MAX_VALUE;
                    break;
                case 14:
                    i13 = 25;
                    break;
                case 20:
                    i13 = 30;
                    break;
                case 21:
                case 22:
                    i13 = 31;
                    break;
                case 30:
                case 31:
                    i13 = 34;
                    break;
            }
            if (Build.VERSION.SDK_INT >= i13 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), a60Var.a())) {
                r61Var.a(num);
            }
        }
    }

    public static r71 c(int[] iArr, int i4) {
        s61 s61Var = v61.f13811b;
        r41.w(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i10 = 0;
        if (iArr == null) {
            iArr = new int[0];
        }
        int i11 = 0;
        while (i10 < iArr.length) {
            rw1 rw1Var = new rw1(iArr[i10], i4);
            int length = objArrCopyOf.length;
            int i12 = i11 + 1;
            int iD = p61.d(length, i12);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i11] = rw1Var;
            i10++;
            i11 = i12;
        }
        return v61.p(objArrCopyOf, i11);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    /* JADX WARN: Code duplicated, block: B:16:0x0042 A[PHI: r4
      0x0042: PHI (r4v3 int) = (r4v2 int), (r4v6 int) binds: [B:11:0x0036, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:75:0x0102  */
    public final Pair b(jy1 jy1Var, a60 a60Var) {
        int i4;
        String str = jy1Var.f9560o;
        int iE = jy1Var.I;
        int i10 = jy1Var.H;
        str.getClass();
        int iG = ea.g(str, jy1Var.f9556k);
        Integer numValueOf = Integer.valueOf(iG);
        w71 w71Var = f12957h;
        if (!w71Var.containsKey(numValueOf)) {
            return null;
        }
        SparseArray sparseArray = this.f12958a;
        if (iG != 18) {
            if (iG != 8) {
                if (iG == 30 && sparseArray.indexOfKey(30) < 0) {
                    iG = 7;
                }
            } else if (sparseArray.indexOfKey(8) >= 0) {
                iG = 8;
                if (iG == 30) {
                    iG = 7;
                }
            } else {
                iG = 7;
            }
        } else if (sparseArray.indexOfKey(18) >= 0) {
            iG = 18;
            if (iG != 8) {
                if (iG == 30) {
                    iG = 7;
                }
            } else if (sparseArray.indexOfKey(8) >= 0) {
                iG = 8;
                if (iG == 30) {
                    iG = 7;
                }
            } else {
                iG = 7;
            }
        } else {
            iG = 6;
        }
        if (sparseArray.indexOfKey(iG) < 0) {
            return null;
        }
        rw1 rw1Var = (rw1) sparseArray.get(iG);
        rw1Var.getClass();
        int iIntValue = rw1Var.f12549b;
        b71 b71Var = rw1Var.f12550c;
        boolean zContains = false;
        if (i10 == -1 || iG == 18) {
            int i11 = jy1Var.J;
            if (i11 == -1) {
                i11 = 48000;
            }
            int i12 = rw1Var.f12548a;
            if (b71Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    iIntValue = 10;
                    while (true) {
                        if (iIntValue <= 0) {
                            iIntValue = 0;
                            break;
                        }
                        int iE2 = zr0.e(iIntValue);
                        if (iE2 != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i12).setSampleRate(i11).setChannelMask(iE2).build(), a60Var.a())) {
                            break;
                        }
                        iIntValue--;
                    }
                } else {
                    Object obj = w71Var.get(Integer.valueOf(i12));
                    iIntValue = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!str.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                if (b71Var != null) {
                    int iE3 = iE != -1 ? iE : zr0.e(i10);
                    if (iE3 != 0) {
                        zContains = b71Var.contains(Integer.valueOf(iE3));
                    }
                } else if (i10 <= iIntValue) {
                    zContains = true;
                }
                if (!zContains) {
                    return null;
                }
            } else if (i10 > 10) {
                return null;
            }
            iIntValue = i10;
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 > 28) {
            i4 = iIntValue;
        } else if (iIntValue == 7) {
            i4 = 8;
        } else if (iIntValue == 3 || iIntValue == 4 || iIntValue == 5) {
            i4 = 6;
        } else {
            i4 = iIntValue;
        }
        HashSet hashSet = r5.f12318a;
        if (i13 <= 26 && "fugu".equals(Build.DEVICE) && i4 == 1) {
            i4 = 2;
        }
        if (iE == -1 || i10 != i4) {
            iE = zr0.e(i4);
        }
        if (iE != 0) {
            return Pair.create(Integer.valueOf(iG), Integer.valueOf(iE));
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sw1) {
            sw1 sw1Var = (sw1) obj;
            SparseArray sparseArray = sw1Var.f12958a;
            String str = zr0.f15760a;
            int i4 = Build.VERSION.SDK_INT;
            SparseArray sparseArray2 = this.f12958a;
            if (i4 < 31) {
                int size = sparseArray2.size();
                if (size == sparseArray.size()) {
                    for (int i10 = 0; i10 < size; i10++) {
                        if (Objects.equals(sparseArray2.valueAt(i10), sparseArray.get(sparseArray2.keyAt(i10)))) {
                        }
                    }
                    if (this.f12959b != sw1Var.f12959b) {
                    }
                }
            } else if (sparseArray2.contentEquals(sparseArray)) {
                if (this.f12959b != sw1Var.f12959b && Objects.equals(this.f12960c, sw1Var.f12960c) && Objects.equals(this.f12961d, sw1Var.f12961d)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iContentHashCode;
        String str = zr0.f15760a;
        int i4 = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.f12958a;
        if (i4 >= 31) {
            iContentHashCode = sparseArray.contentHashCode();
        } else {
            int iHashCode = 17;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i10)) + ((sparseArray.keyAt(i10) + (iHashCode * 31)) * 31);
            }
            iContentHashCode = iHashCode;
        }
        return Objects.hashCode(this.f12961d) + ((Objects.hashCode(this.f12960c) + (((this.f12959b * 31) + iContentHashCode) * 31)) * 31);
    }

    public final String toString() {
        String string = this.f12958a.toString();
        String strValueOf = String.valueOf(this.f12960c);
        String strValueOf2 = String.valueOf(this.f12961d);
        int i4 = this.f12959b;
        int length = String.valueOf(i4).length();
        int length2 = string.length();
        StringBuilder sb2 = new StringBuilder(length + 50 + length2 + 28 + strValueOf.length() + 26 + strValueOf2.length() + 1);
        sb2.append("AudioCapabilities[maxChannelCount=");
        sb2.append(i4);
        sb2.append(", audioProfiles=");
        sb2.append(string);
        a4.a.u(sb2, ", speakerLayoutChannelMasks=", strValueOf, ", spatializerChannelMasks=", strValueOf2);
        sb2.append("]");
        return sb2.toString();
    }
}
