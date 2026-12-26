package com.google.android.gms.ads.internal.adaptersettings;

import com.google.android.gms.internal.ads.tl;
import v7.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
class AdapterSettings {
    private static volatile AdapterSettings instance;
    private final tl adapterSettingsInternal = r.f34166e.f34170d;

    private boolean getBoolean(String str, boolean z2) {
        tl tlVar = this.adapterSettingsInternal;
        tlVar.getClass();
        return !str.startsWith("adapter:") ? z2 : tlVar.f13273c.optBoolean(str, z2);
    }

    private float getFloat(String str, float f10) {
        tl tlVar = this.adapterSettingsInternal;
        tlVar.getClass();
        return !str.startsWith("adapter:") ? f10 : (float) tlVar.f13273c.optDouble(str, f10);
    }

    public static AdapterSettings getInstance() {
        if (instance == null) {
            synchronized (AdapterSettings.class) {
                try {
                    if (instance == null) {
                        instance = new AdapterSettings();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private int getInt(String str, int i4) {
        tl tlVar = this.adapterSettingsInternal;
        tlVar.getClass();
        return !str.startsWith("adapter:") ? i4 : tlVar.f13273c.optInt(str, i4);
    }

    private long getLong(String str, long j) {
        tl tlVar = this.adapterSettingsInternal;
        tlVar.getClass();
        return !str.startsWith("adapter:") ? j : tlVar.f13273c.optLong(str, j);
    }

    private String getString(String str, String str2) {
        tl tlVar = this.adapterSettingsInternal;
        tlVar.getClass();
        return !str.startsWith("adapter:") ? str2 : tlVar.f13273c.optString(str, str2);
    }
}
