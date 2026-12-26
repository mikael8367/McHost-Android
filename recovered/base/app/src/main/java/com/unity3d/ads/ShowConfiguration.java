package com.unity3d.ads;

import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ShowConfiguration {
    private final String customRewardString;
    private final Map<String, String> extras;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {
        private String customRewardString;
        private Map<String, String> extras = u.f35061a;

        public final ShowConfiguration build() {
            return new ShowConfiguration(this.customRewardString, this.extras, null);
        }

        public final Builder withCustomRewardString(String customRewardString) {
            m.f(customRewardString, "customRewardString");
            this.customRewardString = customRewardString;
            return this;
        }

        public final Builder withExtras(Map<String, String> extras) {
            m.f(extras, "extras");
            this.extras = extras;
            return this;
        }
    }

    public /* synthetic */ ShowConfiguration(String str, Map map, g gVar) {
        this(str, map);
    }

    public final String getCustomRewardString() {
        return this.customRewardString;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    private ShowConfiguration(String str, Map<String, String> map) {
        this.customRewardString = str;
        this.extras = map;
    }

    public /* synthetic */ ShowConfiguration(String str, Map map, int i4, g gVar) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? u.f35061a : map);
    }
}
