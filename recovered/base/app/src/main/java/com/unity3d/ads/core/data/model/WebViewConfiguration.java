package com.unity3d.ads.core.data.model;

import com.google.android.recaptcha.internal.a;
import java.util.List;
import kotlin.jvm.internal.m;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class WebViewConfiguration {
    private final List<String> additionalFiles;
    private final String entryPoint;
    private final String type;
    private final int version;

    public WebViewConfiguration(int i4, String entryPoint, List<String> additionalFiles, String type) {
        m.f(entryPoint, "entryPoint");
        m.f(additionalFiles, "additionalFiles");
        m.f(type, "type");
        this.version = i4;
        this.entryPoint = entryPoint;
        this.additionalFiles = additionalFiles;
        this.type = type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebViewConfiguration copy$default(WebViewConfiguration webViewConfiguration, int i4, String str, List list, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i4 = webViewConfiguration.version;
        }
        if ((i10 & 2) != 0) {
            str = webViewConfiguration.entryPoint;
        }
        if ((i10 & 4) != 0) {
            list = webViewConfiguration.additionalFiles;
        }
        if ((i10 & 8) != 0) {
            str2 = webViewConfiguration.type;
        }
        return webViewConfiguration.copy(i4, str, list, str2);
    }

    public final int component1() {
        return this.version;
    }

    public final String component2() {
        return this.entryPoint;
    }

    public final List<String> component3() {
        return this.additionalFiles;
    }

    public final String component4() {
        return this.type;
    }

    public final WebViewConfiguration copy(int i4, String entryPoint, List<String> additionalFiles, String type) {
        m.f(entryPoint, "entryPoint");
        m.f(additionalFiles, "additionalFiles");
        m.f(type, "type");
        return new WebViewConfiguration(i4, entryPoint, additionalFiles, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebViewConfiguration)) {
            return false;
        }
        WebViewConfiguration webViewConfiguration = (WebViewConfiguration) obj;
        return this.version == webViewConfiguration.version && m.a(this.entryPoint, webViewConfiguration.entryPoint) && m.a(this.additionalFiles, webViewConfiguration.additionalFiles) && m.a(this.type, webViewConfiguration.type);
    }

    public final List<String> getAdditionalFiles() {
        return this.additionalFiles;
    }

    public final String getEntryPoint() {
        return this.entryPoint;
    }

    public final String getType() {
        return this.type;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.type.hashCode() + a.e(this.additionalFiles, a.d(Integer.hashCode(this.version) * 31, 31, this.entryPoint), 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("WebViewConfiguration(version=");
        sb2.append(this.version);
        sb2.append(", entryPoint=");
        sb2.append(this.entryPoint);
        sb2.append(", additionalFiles=");
        sb2.append(this.additionalFiles);
        sb2.append(", type=");
        return c.m(sb2, this.type, ')');
    }
}
