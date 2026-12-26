package com.unity3d.ads.core.data.repository;

import af.w0;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.unity3d.ads.core.extensions.TimestampExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import gatewayprotocol.v1.AccelerometerSampleKt;
import gatewayprotocol.v1.DynamicDeviceInfoOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AccelerometerRepository {
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_MAX_SAMPLES = 50;
    public static final int DEFAULT_SAMPLING_INTERVAL_MS = 100;
    private static final long NANOS_PER_MS = 1000000;
    private final ArrayDeque<DynamicDeviceInfoOuterClass.AccelerometerSample> buffer;
    private final Context context;
    private Long lastAcceptedNanos;
    private final Logger logger;
    private int maxSamples;
    private final kg.a nanoTimeProvider;
    private final AtomicBoolean running;
    private long samplingIntervalNanos;
    private final AccelerometerRepository$sensorListener$1 sensorListener;
    private final SessionRepository sessionRepository;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.unity3d.ads.core.data.repository.AccelerometerRepository$sensorListener$1] */
    public AccelerometerRepository(Context context, SessionRepository sessionRepository, Logger logger, kg.a nanoTimeProvider) {
        m.f(context, "context");
        m.f(sessionRepository, "sessionRepository");
        m.f(logger, "logger");
        m.f(nanoTimeProvider, "nanoTimeProvider");
        this.context = context;
        this.sessionRepository = sessionRepository;
        this.logger = logger;
        this.nanoTimeProvider = nanoTimeProvider;
        this.running = new AtomicBoolean(false);
        this.maxSamples = 50;
        this.buffer = new ArrayDeque<>(50);
        this.samplingIntervalNanos = 100000000L;
        this.sensorListener = new SensorEventListener() { // from class: com.unity3d.ads.core.data.repository.AccelerometerRepository$sensorListener$1
            @Override // android.hardware.SensorEventListener
            public void onSensorChanged(SensorEvent sensorEvent) {
                if (sensorEvent == null) {
                    return;
                }
                AccelerometerRepository accelerometerRepository = this.this$0;
                if (accelerometerRepository.shouldAccept(((Number) accelerometerRepository.nanoTimeProvider.invoke()).longValue())) {
                    AccelerometerRepository accelerometerRepository2 = this.this$0;
                    AccelerometerSampleKt.Dsl.Companion companion = AccelerometerSampleKt.Dsl.Companion;
                    DynamicDeviceInfoOuterClass.AccelerometerSample.Builder builderNewBuilder = DynamicDeviceInfoOuterClass.AccelerometerSample.newBuilder();
                    m.e(builderNewBuilder, "newBuilder(...)");
                    AccelerometerSampleKt.Dsl dsl_create = companion._create(builderNewBuilder);
                    dsl_create.setClientTimestamp(TimestampExtensionsKt.fromMillis(System.currentTimeMillis()));
                    dsl_create.setX(sensorEvent.values[0]);
                    dsl_create.setY(sensorEvent.values[1]);
                    dsl_create.setZ(sensorEvent.values[2]);
                    accelerometerRepository2.record(dsl_create._build());
                }
            }

            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(Sensor sensor, int i4) {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void record(DynamicDeviceInfoOuterClass.AccelerometerSample accelerometerSample) {
        synchronized (this.buffer) {
            while (this.buffer.size() >= this.maxSamples) {
                try {
                    this.buffer.pollFirst();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.buffer.addLast(accelerometerSample);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldAccept(long j) {
        synchronized (this.buffer) {
            Long l10 = this.lastAcceptedNanos;
            if (l10 != null && j - l10.longValue() < this.samplingIntervalNanos) {
                return false;
            }
            this.lastAcceptedNanos = Long.valueOf(j);
            return true;
        }
    }

    public final List<DynamicDeviceInfoOuterClass.AccelerometerSample> drainSamples() {
        List<DynamicDeviceInfoOuterClass.AccelerometerSample> listN0;
        synchronized (this.buffer) {
            listN0 = wf.m.N0(this.buffer);
            this.buffer.clear();
        }
        return listN0;
    }

    public final void recordSampleForTest$unity_ads_defaultRelease(DynamicDeviceInfoOuterClass.AccelerometerSample sample) {
        m.f(sample, "sample");
        record(sample);
    }

    public final void recordThrottledSampleForTest$unity_ads_defaultRelease(DynamicDeviceInfoOuterClass.AccelerometerSample sample) {
        m.f(sample, "sample");
        if (shouldAccept(((Number) this.nanoTimeProvider.invoke()).longValue())) {
            record(sample);
        }
    }

    public final void start() {
        if (this.running.get()) {
            return;
        }
        synchronized (this.buffer) {
            this.buffer.clear();
            this.lastAcceptedNanos = null;
        }
        if (this.sessionRepository.isNativeConfigReady()) {
            NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration = this.sessionRepository.getNativeConfiguration();
            if (nativeConfiguration.getFeatureFlags().getCollectAccelerometer()) {
                NativeConfigurationOuterClass.AccelerometerCollectionConfiguration accelerometerCollection = nativeConfiguration.getAccelerometerCollection();
                Integer numValueOf = Integer.valueOf(accelerometerCollection.getSamplingIntervalMs());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : 100;
                Integer numValueOf2 = Integer.valueOf(accelerometerCollection.getMaxSamples());
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 50;
                synchronized (this.buffer) {
                    this.maxSamples = iIntValue2;
                    this.samplingIntervalNanos = ((long) iIntValue) * NANOS_PER_MS;
                }
                Object systemService = this.context.getSystemService("sensor");
                SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
                if (sensorManager == null) {
                    Logger.DefaultImpls.error$default(this.logger, "AccelerometerRepository: SENSOR_SERVICE unavailable", null, 2, null);
                    return;
                }
                Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                if (defaultSensor == null) {
                    Logger.DefaultImpls.error$default(this.logger, "AccelerometerRepository: TYPE_ACCELEROMETER sensor unavailable", null, 2, null);
                    return;
                }
                boolean zRegisterListener = false;
                try {
                    zRegisterListener = sensorManager.registerListener(this.sensorListener, defaultSensor, iIntValue * 1000);
                } catch (IllegalArgumentException e10) {
                    this.logger.error("AccelerometerRepository: registerListener rejected arguments", e10);
                } catch (SecurityException e11) {
                    this.logger.error("AccelerometerRepository: registerListener denied", e11);
                }
                this.running.set(zRegisterListener);
                if (zRegisterListener) {
                    return;
                }
                Logger.DefaultImpls.error$default(this.logger, "AccelerometerRepository: registerListener failed", null, 2, null);
            }
        }
    }

    public final void stop() {
        if (this.running.getAndSet(false)) {
            Object systemService = this.context.getSystemService("sensor");
            SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
            if (sensorManager == null) {
                return;
            }
            try {
                sensorManager.unregisterListener(this.sensorListener);
            } catch (IllegalArgumentException e10) {
                this.logger.error("AccelerometerRepository: unregisterListener rejected arguments", e10);
            }
        }
    }

    public /* synthetic */ AccelerometerRepository(Context context, SessionRepository sessionRepository, Logger logger, kg.a aVar, int i4, g gVar) {
        this(context, sessionRepository, logger, (i4 & 8) != 0 ? new w0(16) : aVar);
    }
}
