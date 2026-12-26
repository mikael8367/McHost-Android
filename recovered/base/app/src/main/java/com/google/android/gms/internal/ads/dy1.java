package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class dy1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r71 f7464a = v61.j(12);

    public static v61 a(AudioDeviceInfo audioDeviceInfo) {
        List audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator.comparing(vw1.f13997c).reversed());
        Iterator it = audioProfiles.iterator();
        while (it.hasNext()) {
            AudioProfile audioProfileF = ow1.f(it.next());
            if (audioProfileF.getEncapsulationType() != 1 && zr0.d(audioProfileF.getFormat())) {
                for (int i4 : audioProfileF.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i4));
                }
            }
        }
        return v61.n(treeSet);
    }
}
