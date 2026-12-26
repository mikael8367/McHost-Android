package com.unity3d.ads.core.domain;

import cf.j5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.StringExtensionsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.m;
import ph.k;
import wf.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidGetIsAdActivity {
    private final vf.d activities$delegate;
    private final SessionRepository sessionRepository;

    public AndroidGetIsAdActivity(SessionRepository sessionRepository) {
        m.f(sessionRepository, "sessionRepository");
        this.sessionRepository = sessionRepository;
        this.activities$delegate = j5.z(new a(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List activities_delegate$lambda$1(AndroidGetIsAdActivity androidGetIsAdActivity) {
        List<ByteString> observableAndroidActivitiesList = androidGetIsAdActivity.sessionRepository.getNativeConfiguration().getObservableAndroidActivitiesList();
        m.e(observableAndroidActivitiesList, "getObservableAndroidActivitiesList(...)");
        ArrayList arrayList = new ArrayList(n.T(observableAndroidActivitiesList, 10));
        Iterator<T> it = observableAndroidActivitiesList.iterator();
        while (it.hasNext()) {
            byte[] byteArray = ((ByteString) it.next()).toByteArray();
            byte[] data = Arrays.copyOf(byteArray, byteArray.length);
            k kVar = k.f30008d;
            m.f(data, "data");
            byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
            m.e(bArrCopyOf, "copyOf(...)");
            arrayList.add(new k(bArrCopyOf));
        }
        return arrayList;
    }

    private final List<k> getActivities() {
        return (List) this.activities$delegate.getValue();
    }

    public final boolean invoke(String activityName) {
        m.f(activityName, "activityName");
        String sHA256Hash = StringExtensionsKt.getSHA256Hash(activityName);
        k kVar = k.f30008d;
        return getActivities().contains(kj.d.g(sHA256Hash));
    }
}
