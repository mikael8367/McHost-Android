package com.unity3d.ads.core.data.datasource;

import af.x2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.SystemClock;
import android.os.ext.SdkExtensions;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.webkit.WebSettings;
import cf.j5;
import cf.n5;
import cf.th;
import cg.c;
import cg.e;
import com.unity3d.ads.core.domain.ShouldUseLazyStaticDeviceInfo;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.core.utils.GetExternalStorageDirKt;
import com.unity3d.ads.core.utils.GetMemoryValueFromStringKt;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.AdvertisingId;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.device.MimeTypes;
import com.unity3d.services.core.device.OpenAdvertisingId;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.preferences.AndroidPreferences;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import com.unity3d.services.core.properties.SdkProperties;
import gatewayprotocol.v1.StaticDeviceInfoKt;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import hg.l;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.security.auth.x500.X500Principal;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.sync.Mutex;
import sg.k;
import sg.r;
import vf.d;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidStaticDeviceInfoDataSource implements StaticDeviceInfoDataSource {
    public static final String ALGORITHM_SHA1 = "SHA-1";
    public static final String APP_VERSION_FAKE = "FakeVersionName";
    public static final String BINARY_SU = "su";
    public static final String CERTIFICATE_TYPE_X509 = "X.509";
    public static final Companion Companion = new Companion(null);
    public static final String ENVIRONMENT_VARIABLE_PATH = "PATH";
    public static final String PLATFORM_ANDROID = "android";
    public static final String STORE_GOOGLE = "google";
    private final X500Principal DEBUG_CERT;
    private final AnalyticsDataSource analyticsDataSource;
    private final d baseStaticDeviceInfo$delegate;
    private final d cachedAppVersion$delegate;
    private final d cachedDiskSpace$delegate;
    private final d cachedInstaller$delegate;
    private final d cachedRamMemory$delegate;
    private final Context context;
    private volatile StaticDeviceInfoOuterClass.StaticDeviceInfo enrichedStaticDeviceInfo;
    private final Mutex fetchMutex;
    private final ByteStringDataSource glInfoStore;
    private final Logger logger;
    private final StoreDataSource storeDataSource;
    private final UnityBootConfigDataSource unityBootConfigDataSource;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Device.MemoryInfoType.values().length];
            try {
                iArr[Device.MemoryInfoType.TOTAL_MEMORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Device.MemoryInfoType.FREE_MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource", f = "AndroidStaticDeviceInfoDataSource.kt", l = {914, 133}, m = "fetch")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidStaticDeviceInfoDataSource.this.fetch(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getGPUModel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource", f = "AndroidStaticDeviceInfoDataSource.kt", l = {536}, m = "getGPUModel")
    public static final class C00401 extends c {
        int label;
        /* synthetic */ Object result;

        public C00401(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidStaticDeviceInfoDataSource.this.getGPUModel(this);
        }
    }

    public AndroidStaticDeviceInfoDataSource(Context context, ByteStringDataSource glInfoStore, AnalyticsDataSource analyticsDataSource, StoreDataSource storeDataSource, UnityBootConfigDataSource unityBootConfigDataSource, Logger logger, ShouldUseLazyStaticDeviceInfo shouldUseLazyStaticDeviceInfo) {
        m.f(context, "context");
        m.f(glInfoStore, "glInfoStore");
        m.f(analyticsDataSource, "analyticsDataSource");
        m.f(storeDataSource, "storeDataSource");
        m.f(unityBootConfigDataSource, "unityBootConfigDataSource");
        m.f(logger, "logger");
        m.f(shouldUseLazyStaticDeviceInfo, "shouldUseLazyStaticDeviceInfo");
        this.context = context;
        this.glInfoStore = glInfoStore;
        this.analyticsDataSource = analyticsDataSource;
        this.storeDataSource = storeDataSource;
        this.unityBootConfigDataSource = unityBootConfigDataSource;
        this.logger = logger;
        this.DEBUG_CERT = new X500Principal("CN=Android Debug,O=Android,C=US");
        final int i4 = 0;
        this.baseStaticDeviceInfo$delegate = j5.z(new kg.a(this) { // from class: com.unity3d.ads.core.data.datasource.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource f18819b;

            {
                this.f18819b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$1(this.f18819b);
                    case 1:
                        return this.f18819b.getAppVersion();
                    case 2:
                        return Long.valueOf(AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$3(this.f18819b));
                    case 3:
                        return Long.valueOf(this.f18819b.getTotalMemory());
                    default:
                        return this.f18819b.getInstallerPackageName();
                }
            }
        });
        this.fetchMutex = new dh.b();
        final int i10 = 1;
        this.cachedAppVersion$delegate = j5.z(new kg.a(this) { // from class: com.unity3d.ads.core.data.datasource.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource f18819b;

            {
                this.f18819b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$1(this.f18819b);
                    case 1:
                        return this.f18819b.getAppVersion();
                    case 2:
                        return Long.valueOf(AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$3(this.f18819b));
                    case 3:
                        return Long.valueOf(this.f18819b.getTotalMemory());
                    default:
                        return this.f18819b.getInstallerPackageName();
                }
            }
        });
        final int i11 = 2;
        this.cachedDiskSpace$delegate = j5.z(new kg.a(this) { // from class: com.unity3d.ads.core.data.datasource.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource f18819b;

            {
                this.f18819b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$1(this.f18819b);
                    case 1:
                        return this.f18819b.getAppVersion();
                    case 2:
                        return Long.valueOf(AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$3(this.f18819b));
                    case 3:
                        return Long.valueOf(this.f18819b.getTotalMemory());
                    default:
                        return this.f18819b.getInstallerPackageName();
                }
            }
        });
        final int i12 = 3;
        this.cachedRamMemory$delegate = j5.z(new kg.a(this) { // from class: com.unity3d.ads.core.data.datasource.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource f18819b;

            {
                this.f18819b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$1(this.f18819b);
                    case 1:
                        return this.f18819b.getAppVersion();
                    case 2:
                        return Long.valueOf(AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$3(this.f18819b));
                    case 3:
                        return Long.valueOf(this.f18819b.getTotalMemory());
                    default:
                        return this.f18819b.getInstallerPackageName();
                }
            }
        });
        final int i13 = 4;
        this.cachedInstaller$delegate = j5.z(new kg.a(this) { // from class: com.unity3d.ads.core.data.datasource.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource f18819b;

            {
                this.f18819b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$1(this.f18819b);
                    case 1:
                        return this.f18819b.getAppVersion();
                    case 2:
                        return Long.valueOf(AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$3(this.f18819b));
                    case 3:
                        return Long.valueOf(this.f18819b.getTotalMemory());
                    default:
                        return this.f18819b.getInstallerPackageName();
                }
            }
        });
        if (shouldUseLazyStaticDeviceInfo.invoke()) {
            return;
        }
        getBaseStaticDeviceInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StaticDeviceInfoOuterClass.StaticDeviceInfo baseStaticDeviceInfo_delegate$lambda$1(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource) {
        StaticDeviceInfoKt.Dsl.Companion companion = StaticDeviceInfoKt.Dsl.Companion;
        StaticDeviceInfoOuterClass.StaticDeviceInfo.Builder builderNewBuilder = StaticDeviceInfoOuterClass.StaticDeviceInfo.newBuilder();
        m.e(builderNewBuilder, "newBuilder(...)");
        StaticDeviceInfoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setBundleId(androidStaticDeviceInfoDataSource.getAppName());
        dsl_create.setBundleVersion(androidStaticDeviceInfoDataSource.getBundleVersion());
        dsl_create.setAppDebuggable(androidStaticDeviceInfoDataSource.isAppDebuggable());
        dsl_create.setRooted(androidStaticDeviceInfoDataSource.isRooted());
        dsl_create.setOsVersion(androidStaticDeviceInfoDataSource.getOsVersion());
        dsl_create.setDeviceMake(androidStaticDeviceInfoDataSource.getManufacturer());
        dsl_create.setDeviceModel(androidStaticDeviceInfoDataSource.getModel());
        dsl_create.setWebviewUa(androidStaticDeviceInfoDataSource.getWebViewUserAgent());
        dsl_create.setScreenDensity(androidStaticDeviceInfoDataSource.getScreenDensity());
        dsl_create.setScreenWidth(androidStaticDeviceInfoDataSource.getScreenWidth());
        dsl_create.setScreenHeight(androidStaticDeviceInfoDataSource.getScreenHeight());
        dsl_create.setScreenSize(androidStaticDeviceInfoDataSource.getScreenLayout());
        dsl_create.addAllStores(dsl_create.getStores(), getStores$default(androidStaticDeviceInfoDataSource, null, 1, null));
        dsl_create.setTotalDiskSpace(androidStaticDeviceInfoDataSource.getTotalDiskSpace());
        dsl_create.setTotalDiskSpaceBytes(androidStaticDeviceInfoDataSource.getTotalSpaceBytes(GetExternalStorageDirKt.getExternalStorageDir(androidStaticDeviceInfoDataSource.context)));
        dsl_create.addAllKeyboardLanguages(dsl_create.getKeyboardLanguages(), androidStaticDeviceInfoDataSource.getKeyboardLanguages());
        dsl_create.setTotalRamMemory(androidStaticDeviceInfoDataSource.getTotalRamMemory());
        dsl_create.setCpuModel(androidStaticDeviceInfoDataSource.getCPUModel());
        dsl_create.setCpuCount(androidStaticDeviceInfoDataSource.getCPUCount());
        dsl_create.setAndroid(androidStaticDeviceInfoDataSource.fetchAndroidStaticDeviceInfo());
        dsl_create.setMadeWithUnity(MadeWithUnityDetector.isMadeWithUnity());
        return dsl_create._build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long cachedDiskSpace_delegate$lambda$3(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource) {
        return androidStaticDeviceInfoDataSource.getTotalSpace(GetExternalStorageDirKt.getExternalStorageDir(androidStaticDeviceInfoDataSource.context));
    }

    private final StaticDeviceInfoOuterClass.StaticDeviceInfo.Android fetchAndroidStaticDeviceInfo() {
        StaticDeviceInfoKt staticDeviceInfoKt = StaticDeviceInfoKt.INSTANCE;
        StaticDeviceInfoKt.AndroidKt.Dsl.Companion companion = StaticDeviceInfoKt.AndroidKt.Dsl.Companion;
        StaticDeviceInfoOuterClass.StaticDeviceInfo.Android.Builder builderNewBuilder = StaticDeviceInfoOuterClass.StaticDeviceInfo.Android.newBuilder();
        m.e(builderNewBuilder, "newBuilder(...)");
        StaticDeviceInfoKt.AndroidKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setApiLevel(getApiLevel());
        dsl_create.setVersionCode(getVersionCode());
        dsl_create.setAndroidFingerprint(getFingerprint());
        dsl_create.setAppInstaller(getInstallSource());
        dsl_create.setApkDeveloperSigningCertificateHash(getCertificateFingerprint());
        dsl_create.setBuildBoard(getBoard());
        dsl_create.setBuildBrand(getBrand());
        dsl_create.setBuildDevice(getDevice());
        dsl_create.setBuildDisplay(getDisplay());
        dsl_create.setBuildFingerprint(getFingerprint());
        dsl_create.setBuildHardware(getHardware());
        dsl_create.setBuildHost(getHost());
        dsl_create.setBuildBootloader(getBootloader());
        dsl_create.setBuildProduct(getProduct());
        dsl_create.setExtensionVersion(getExtensionVersion());
        String buildId = getBuildId();
        if (buildId != null) {
            dsl_create.setBuildId(buildId);
        }
        dsl_create.setPhoneType(getPhoneType());
        dsl_create.setSimOperator(getSimOperator());
        dsl_create.setJvmMaxMemory(getJvmMaxMemory());
        return dsl_create._build();
    }

    private final int getApiLevel() {
        return Build.VERSION.SDK_INT;
    }

    private final long getAppStartTime() {
        return SdkProperties.getInitializationTimeEpoch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAppVersion() {
        String packageName = this.context.getPackageName();
        PackageManager packageManager = this.context.getPackageManager();
        try {
            String str = packageManager.getPackageInfo(packageName, 0).versionName == null ? APP_VERSION_FAKE : packageManager.getPackageInfo(packageName, 0).versionName;
            m.c(str);
            return str;
        } catch (PackageManager.NameNotFoundException e10) {
            this.logger.error("Error getting package info", e10);
            return "";
        }
    }

    private final StaticDeviceInfoOuterClass.StaticDeviceInfo getBaseStaticDeviceInfo() {
        return (StaticDeviceInfoOuterClass.StaticDeviceInfo) this.baseStaticDeviceInfo$delegate.getValue();
    }

    private final long getCPUCount() {
        return Runtime.getRuntime().availableProcessors();
    }

    private final String getCPUModel() {
        if (Build.VERSION.SDK_INT >= 31) {
            String str = Build.SOC_MODEL;
            m.c(str);
            return str;
        }
        try {
            return (String) wf.m.t0(l.z(new File("/proc/cpuinfo")));
        } catch (FileNotFoundException e10) {
            this.logger.error("Error reading CPU model", e10);
            return "";
        }
    }

    private final String getCachedAppVersion() {
        return (String) this.cachedAppVersion$delegate.getValue();
    }

    private final long getCachedDiskSpace() {
        return ((Number) this.cachedDiskSpace$delegate.getValue()).longValue();
    }

    private final String getCachedInstaller() {
        return (String) this.cachedInstaller$delegate.getValue();
    }

    private final long getCachedRamMemory() {
        return ((Number) this.cachedRamMemory$delegate.getValue()).longValue();
    }

    private final String getCertificateFingerprint() {
        try {
            Signature[] signatureArr = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 64).signatures;
            if (signatureArr == null) {
                return "";
            }
            if (signatureArr.length == 0) {
                return "";
            }
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance(CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()));
            m.d(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            String hexString = Utilities.toHexString(MessageDigest.getInstance(ALGORITHM_SHA1).digest(((X509Certificate) certificateGenerateCertificate).getEncoded()));
            m.e(hexString, "toHexString(...)");
            return hexString;
        } catch (Exception e10) {
            this.logger.error("Exception when signing certificate fingerprint", e10);
            return "";
        }
    }

    private final float getDisplayMetricDensity() {
        DisplayMetrics displayMetrics;
        Resources resources = this.context.getResources();
        return (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : displayMetrics.density;
    }

    private final int getExtensionVersion() {
        if (Build.VERSION.SDK_INT >= 30) {
            return SdkExtensions.getExtensionVersion(30);
        }
        return -1;
    }

    private final String getFingerprint() {
        String str = Build.FINGERPRINT;
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getGPUModel(ag.c cVar) {
        C00401 c00401;
        if (cVar instanceof C00401) {
            c00401 = (C00401) cVar;
            int i4 = c00401.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00401.label = i4 - Integer.MIN_VALUE;
            } else {
                c00401 = new C00401(cVar);
            }
        } else {
            c00401 = new C00401(cVar);
        }
        Object obj = c00401.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = c00401.label;
        if (i10 == 0) {
            n5.y(obj);
            ByteStringDataSource byteStringDataSource = this.glInfoStore;
            c00401.label = 1;
            obj = byteStringDataSource.get(c00401);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return ((ByteStringStoreOuterClass.ByteStringStore) obj).getData().toString(sg.a.f32172a);
    }

    private final String getGameId() {
        String gameId = ClientProperties.getGameId();
        return gameId == null ? "" : gameId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getInstallerPackageName() {
        String installerPackageName = this.context.getPackageManager().getInstallerPackageName(this.context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    private final long getJvmMaxMemory() {
        return Runtime.getRuntime().maxMemory();
    }

    private final List<String> getKeyboardLanguages() {
        t tVar = t.f35060a;
        try {
            Object systemService = this.context.getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager == null) {
                return tVar;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            List<InputMethodInfo> inputMethodList = inputMethodManager.getInputMethodList();
            m.e(inputMethodList, "getInputMethodList(...)");
            Iterator<T> it = inputMethodList.iterator();
            while (it.hasNext()) {
                List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList((InputMethodInfo) it.next(), true);
                m.c(enabledInputMethodSubtypeList);
                Iterator<T> it2 = enabledInputMethodSubtypeList.iterator();
                while (it2.hasNext()) {
                    String locale = ((InputMethodSubtype) it2.next()).getLocale();
                    m.e(locale, "getLocale(...)");
                    if (locale.length() > 0) {
                        linkedHashSet.add(locale);
                    }
                }
            }
            return wf.m.N0(linkedHashSet);
        } catch (Exception e10) {
            this.logger.error("Error getting keyboard languages", e10);
            return tVar;
        }
    }

    private final long getMemoryInfo(Device.MemoryInfoType memoryInfoType) throws IOException {
        int i4 = WhenMappings.$EnumSwitchMapping$0[memoryInfoType.ordinal()];
        int i10 = 1;
        if (i4 != 1) {
            i10 = 2;
            if (i4 != 2) {
                throw new bb.m(false);
            }
        }
        String line = null;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
            for (int i11 = 0; i11 < i10; i11++) {
                try {
                    line = randomAccessFile.readLine();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(randomAccessFile, th2);
                        throw th3;
                    }
                }
            }
            randomAccessFile.close();
        } catch (FileNotFoundException e10) {
            this.logger.error("Error reading memory info", e10);
        }
        return GetMemoryValueFromStringKt.getMemoryValueFromString(line);
    }

    private final ArrayList<String> getNewAbiList() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArr = Build.SUPPORTED_ABIS;
        arrayList.addAll(th.F(Arrays.copyOf(strArr, strArr.length)));
        return arrayList;
    }

    private final List<String> getOldAbiList() {
        ArrayList arrayList = new ArrayList();
        String CPU_ABI = Build.CPU_ABI;
        m.e(CPU_ABI, "CPU_ABI");
        arrayList.add(CPU_ABI);
        String CPU_ABI2 = Build.CPU_ABI2;
        m.e(CPU_ABI2, "CPU_ABI2");
        arrayList.add(CPU_ABI2);
        return arrayList;
    }

    private final String getOpenAdvertisingTrackingId() {
        String openAdvertisingTrackingId = OpenAdvertisingId.getOpenAdvertisingTrackingId();
        return openAdvertisingTrackingId == null ? "" : openAdvertisingTrackingId;
    }

    private final int getPhoneType() {
        Object systemService = this.context.getSystemService("phone");
        m.d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        return ((TelephonyManager) systemService).getPhoneType();
    }

    private final String getPlatform() {
        return PLATFORM_ANDROID;
    }

    private final int getScreenDensity() {
        DisplayMetrics displayMetrics;
        Resources resources = this.context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.densityDpi;
    }

    private final int getScreenHeight() {
        DisplayMetrics displayMetrics;
        Resources resources = this.context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.heightPixels;
    }

    private final int getScreenLayout() {
        return this.context.getResources().getConfiguration().screenLayout;
    }

    private final int getScreenWidth() {
        DisplayMetrics displayMetrics;
        Resources resources = this.context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.widthPixels;
    }

    private final String getSimOperator() {
        Object systemService = this.context.getSystemService("phone");
        m.d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        String simOperator = ((TelephonyManager) systemService).getSimOperator();
        m.e(simOperator, "getSimOperator(...)");
        return simOperator;
    }

    private final List<String> getStores(List<String> list) {
        return this.storeDataSource.fetchStores(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getStores$default(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = t.f35060a;
        }
        return androidStaticDeviceInfoDataSource.getStores(list);
    }

    private final long getTotalSpaceBytes(File file) {
        if (file == null || !file.exists()) {
            return -1L;
        }
        return file.getTotalSpace();
    }

    private final int getVersionCode() {
        return 42100;
    }

    private final String getVersionName() {
        return "4.21.0";
    }

    private final String getWebViewUserAgent() {
        try {
            String defaultUserAgent = WebSettings.getDefaultUserAgent(this.context);
            m.c(defaultUserAgent);
            return defaultUserAgent;
        } catch (Exception e10) {
            this.logger.error("Exception getting webview user agent", e10);
            return "";
        }
    }

    private final boolean isAppDebuggable() {
        PackageManager packageManager = this.context.getPackageManager();
        m.e(packageManager, "getPackageManager(...)");
        String packageName = this.context.getPackageName();
        m.e(packageName, "getPackageName(...)");
        boolean z2 = true;
        boolean zA = false;
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 0);
            m.e(applicationInfo, "getApplicationInfo(...)");
            int i4 = applicationInfo.flags & 2;
            applicationInfo.flags = i4;
            if (i4 != 0) {
                zA = true;
                z2 = false;
            } else {
                z2 = false;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            this.logger.error("Could not find name", e10);
        }
        if (z2) {
            try {
                kotlin.jvm.internal.b bVarI = m.i(packageManager.getPackageInfo(packageName, 64).signatures);
                while (bVarI.hasNext()) {
                    Certificate certificateGenerateCertificate = CertificateFactory.getInstance(CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(((Signature) bVarI.next()).toByteArray()));
                    m.d(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    zA = m.a(((X509Certificate) certificateGenerateCertificate).getSubjectX500Principal(), this.DEBUG_CERT);
                    if (zA) {
                        break;
                    }
                }
            } catch (PackageManager.NameNotFoundException e11) {
                this.logger.error("Could not find name", e11);
            } catch (CertificateException e12) {
                this.logger.error("Certificate exception", e12);
            }
        }
        return zA;
    }

    private final boolean isHardwareAccelerated(MediaCodecInfo mediaCodecInfo, String str) {
        if (getApiLevel() >= 29) {
            return isHardwareAcceleratedV29(mediaCodecInfo);
        }
        return !isSoftwareOnly(mediaCodecInfo, str);
    }

    private final boolean isHardwareAcceleratedV29(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    private final boolean isRooted() {
        try {
            return searchPathForBinary(BINARY_SU);
        } catch (Exception e10) {
            this.logger.error("Rooted check failed", e10);
            return false;
        }
    }

    private final boolean isSoftwareOnly(MediaCodecInfo mediaCodecInfo, String str) {
        if (getApiLevel() >= 29) {
            return isSoftwareOnlyV29(mediaCodecInfo);
        }
        String name = mediaCodecInfo.getName();
        m.e(name, "getName(...)");
        String lowerCase = name.toLowerCase(Locale.ROOT);
        m.e(lowerCase, "toLowerCase(...)");
        if (!r.Y(lowerCase, "arc.", false)) {
            if (r.Y(lowerCase, "omx.google.", false) || r.Y(lowerCase, "omx.ffmpeg.", false)) {
                return true;
            }
            if ((r.Y(lowerCase, "omx.sec.", false) && k.e0(lowerCase, ".sw.", false)) || lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") || r.Y(lowerCase, "c2.android.", false) || r.Y(lowerCase, "c2.google.", false)) {
                return true;
            }
            if (!r.Y(lowerCase, "omx.", false) && !r.Y(lowerCase, "c2.", false)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isSoftwareOnlyV29(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    private final boolean isTestMode() {
        return SdkProperties.isTestMode();
    }

    private final boolean searchPathForBinary(String str) {
        List listE;
        Collection collectionI0;
        File[] fileArrListFiles;
        String str2 = System.getenv(ENVIRONMENT_VARIABLE_PATH);
        if (str2 != null) {
            Pattern patternCompile = Pattern.compile(":");
            m.e(patternCompile, "compile(...)");
            k.E0(0);
            Matcher matcher = patternCompile.matcher(str2);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList.add(str2.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(str2.subSequence(iEnd, str2.length()).toString());
                listE = arrayList;
            } else {
                listE = th.E(str2.toString());
            }
            if (listE.isEmpty()) {
                collectionI0 = t.f35060a;
                break;
            }
            ListIterator listIterator = listE.listIterator(listE.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    collectionI0 = t.f35060a;
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    collectionI0 = wf.m.I0(listE, listIterator.nextIndex() + 1);
                    break;
                }
            }
            String[] strArr = (String[]) collectionI0.toArray(new String[0]);
            if (strArr != null) {
                for (String str3 : strArr) {
                    File file = new File(str3);
                    if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                        kotlin.jvm.internal.b bVarI = m.i(fileArrListFiles);
                        while (bVarI.hasNext()) {
                            if (m.a(((File) bVarI.next()).getName(), str)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private final List<MediaCodecInfo> selectAllDecodeCodecs(String str) {
        ArrayList arrayList = new ArrayList();
        int codecCount = MediaCodecList.getCodecCount();
        for (int i4 = 0; i4 < codecCount; i4++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i4);
            if (!codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (r.R(str2, str) && isHardwareAccelerated(codecInfoAt, str)) {
                        arrayList.add(codecInfoAt);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b6 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:33:0x0079, B:35:0x007d, B:38:0x0084, B:40:0x00b6), top: B:48:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public Object fetch(List<String> list, ag.c cVar) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        Throwable th2;
        Mutex mutex2;
        StaticDeviceInfoOuterClass.StaticDeviceInfo baseStaticDeviceInfo;
        List<String> list2;
        String str;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj = anonymousClass1.result;
        Object obj2 = bg.a.f2840a;
        int i10 = anonymousClass1.label;
        try {
            if (i10 == 0) {
                n5.y(obj);
                StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo = this.enrichedStaticDeviceInfo;
                if (staticDeviceInfo != null) {
                    return staticDeviceInfo;
                }
                mutex = this.fetchMutex;
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = mutex;
                anonymousClass1.label = 1;
                if (mutex.I(anonymousClass1) != obj2) {
                }
                return obj2;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) anonymousClass1.L$1;
                list2 = (List) anonymousClass1.L$0;
                try {
                    n5.y(obj);
                    str = (String) obj;
                    if (str != null || str.length() == 0) {
                        baseStaticDeviceInfo = getBaseStaticDeviceInfo();
                    } else {
                        StaticDeviceInfoOuterClass.StaticDeviceInfo baseStaticDeviceInfo2 = getBaseStaticDeviceInfo();
                        StaticDeviceInfoKt.Dsl.Companion companion = StaticDeviceInfoKt.Dsl.Companion;
                        StaticDeviceInfoOuterClass.StaticDeviceInfo.Builder builder = baseStaticDeviceInfo2.toBuilder();
                        m.e(builder, "toBuilder(...)");
                        StaticDeviceInfoKt.Dsl dsl_create = companion._create(builder);
                        dsl_create.setGpuModel(str);
                        dsl_create.clearStores(dsl_create.getStores());
                        dsl_create.addAllStores(dsl_create.getStores(), getStores(list2));
                        baseStaticDeviceInfo = dsl_create._build();
                        this.enrichedStaticDeviceInfo = baseStaticDeviceInfo;
                    }
                    mutex = mutex2;
                    mutex.Q(null);
                    return baseStaticDeviceInfo;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            Mutex mutex3 = (Mutex) anonymousClass1.L$1;
            List<String> list3 = (List) anonymousClass1.L$0;
            n5.y(obj);
            mutex = mutex3;
            list = list3;
            baseStaticDeviceInfo = this.enrichedStaticDeviceInfo;
            if (baseStaticDeviceInfo == null) {
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = mutex;
                anonymousClass1.label = 2;
                Object gPUModel = getGPUModel(anonymousClass1);
                if (gPUModel != obj2) {
                    list2 = list;
                    mutex2 = mutex;
                    obj = gPUModel;
                    str = (String) obj;
                    if (str != null) {
                        baseStaticDeviceInfo = getBaseStaticDeviceInfo();
                    } else {
                        baseStaticDeviceInfo = getBaseStaticDeviceInfo();
                    }
                    mutex = mutex2;
                }
                return obj2;
            }
            mutex.Q(null);
            return baseStaticDeviceInfo;
        } catch (Throwable th4) {
            Mutex mutex4 = mutex;
            th2 = th4;
            mutex2 = mutex4;
            mutex2.Q(null);
            throw th2;
        }
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public StaticDeviceInfoOuterClass.StaticDeviceInfo fetchCached() {
        StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo = this.enrichedStaticDeviceInfo;
        return staticDeviceInfo == null ? getBaseStaticDeviceInfo() : staticDeviceInfo;
    }

    public final String getAdvertisingTrackingId() {
        String advertisingTrackingId = AdvertisingId.getAdvertisingTrackingId();
        return advertisingTrackingId == null ? "" : advertisingTrackingId;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getAnalyticsUserId() {
        return this.analyticsDataSource.getUserId();
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getAppName() {
        String packageName = this.context.getPackageName();
        m.e(packageName, "getPackageName(...)");
        return packageName;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public Object getAuid(ag.c cVar) {
        String string = AndroidPreferences.getString(UnityAdsConstants.Preferences.PREF_NAME_AUID, UnityAdsConstants.Preferences.PREF_KEY_AUID);
        if (string == null) {
            return null;
        }
        return string;
    }

    public final String getBoard() {
        String str = Build.BOARD;
        return str == null ? "" : str;
    }

    public final String getBootloader() {
        String str = Build.BOOTLOADER;
        return str == null ? "" : str;
    }

    public final String getBrand() {
        String str = Build.BRAND;
        return str == null ? "" : str;
    }

    public final String getBuildId() {
        return Build.ID;
    }

    public final String getBuildVersionIncremental() {
        return Build.VERSION.INCREMENTAL;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getBundleVersion() {
        return getCachedAppVersion();
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getDevice() {
        String str = Build.DEVICE;
        return str == null ? "" : str;
    }

    public final String getDisplay() {
        String str = Build.DISPLAY;
        return str == null ? "" : str;
    }

    public final String getHardware() {
        String str = Build.HARDWARE;
        return str == null ? "" : str;
    }

    public final String getHost() {
        String str = Build.HOST;
        return str == null ? "" : str;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public Object getIdfi(ag.c cVar) {
        String string = AndroidPreferences.getString(UnityAdsConstants.Preferences.PREF_NAME_IDFI, UnityAdsConstants.Preferences.PREF_KEY_IDFI);
        if (string == null) {
            string = null;
        }
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        AndroidPreferences.setString(UnityAdsConstants.Preferences.PREF_NAME_IDFI, UnityAdsConstants.Preferences.PREF_KEY_IDFI, string2);
        return string2;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getInstallSource() {
        return getCachedInstaller();
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getManufacturer() {
        String str = Build.MANUFACTURER;
        return str == null ? "" : str;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getModel() {
        String str = Build.MODEL;
        return str == null ? "" : str;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getOsVersion() {
        String str = Build.VERSION.RELEASE;
        return str == null ? "" : str;
    }

    public final String getProduct() {
        String str = Build.PRODUCT;
        return str == null ? "" : str;
    }

    public final List<Sensor> getSensorList() {
        Object systemService = this.context.getSystemService("sensor");
        m.d(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        List<Sensor> sensorList = ((SensorManager) systemService).getSensorList(-1);
        m.e(sensorList, "getSensorList(...)");
        return sensorList;
    }

    public final List<String> getSupportedAbis() {
        return getApiLevel() < 21 ? getOldAbiList() : getNewAbiList();
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public long getSystemBootTime() {
        return (System.currentTimeMillis() - SystemClock.elapsedRealtime()) / ((long) 1000);
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public long getTotalDiskSpace() {
        return getCachedDiskSpace();
    }

    public final long getTotalMemory() {
        return getMemoryInfo(Device.MemoryInfoType.TOTAL_MEMORY);
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public long getTotalRamMemory() {
        return getCachedRamMemory();
    }

    public final long getTotalSpace(File file) {
        if (file == null || !file.exists()) {
            return -1L;
        }
        return x2.q(file.getTotalSpace() / ((long) 1024));
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public Object getUnityBuildGuid(ag.c cVar) {
        return this.unityBootConfigDataSource.getValue("build-guid");
    }

    public final boolean hasX264Decoder() {
        return !selectAllDecodeCodecs(MimeTypes.VIDEO_H264).isEmpty();
    }

    public final boolean hasX265Decoder() {
        return !selectAllDecodeCodecs(MimeTypes.VIDEO_H265).isEmpty();
    }

    public final boolean isLimitOpenAdTrackingEnabled() {
        return OpenAdvertisingId.getLimitedOpenAdTracking();
    }
}
