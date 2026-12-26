package com.unity3d.ads.metadata;

import android.content.Context;
import com.unity3d.services.core.device.StorageManager;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class MediationMetaData extends MetaData {
    public static final String KEY_MISSED_IMPRESSION_ORDINAL = "missedImpressionOrdinal";
    public static final String KEY_NAME = "name";
    public static final String KEY_ORDINAL = "ordinal";
    public static final String KEY_VERSION = "version";

    @Deprecated
    public MediationMetaData(Context context) {
        super(context);
        setCategory("mediation");
    }

    @Override // com.unity3d.ads.metadata.MetaData
    public StorageManager.StorageType getStorageType() {
        return StorageManager.StorageType.MEMORY;
    }

    public void setMissedImpressionOrdinal(int i4) {
        set(KEY_MISSED_IMPRESSION_ORDINAL, Integer.valueOf(i4));
    }

    @Deprecated
    public void setName(String str) {
        set(KEY_NAME, str);
    }

    public void setOrdinal(int i4) {
        set(KEY_ORDINAL, Integer.valueOf(i4));
    }

    @Deprecated
    public void setVersion(String str) {
        set("version", str);
    }
}
