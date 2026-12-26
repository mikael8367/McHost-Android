package com.unity3d.services.core.di;

import af.w0;
import android.content.Context;
import cf.j5;
import cf.oj;
import cf.th;
import com.unity3d.ads.adplayer.AdPlayerScope;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.DisplayRecovererFactory;
import com.unity3d.ads.adplayer.DisplayRecovererKt;
import com.unity3d.ads.adplayer.probe.AndroidWebViewProbe;
import com.unity3d.ads.adplayer.probe.WebViewProbe;
import com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool;
import com.unity3d.ads.adplayer.webviewpool.PoolEntry;
import com.unity3d.ads.adplayer.webviewpool.PooledWebViewContainerFactory;
import com.unity3d.ads.adplayer.webviewpool.WebViewPool;
import com.unity3d.ads.core.configuration.AndroidManifestIntPropertyReader;
import com.unity3d.ads.core.configuration.AndroidManifestStringPropertyReader;
import com.unity3d.ads.core.configuration.GameServerIdReader;
import com.unity3d.ads.core.configuration.MediationInitBlobMetadataReader;
import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import com.unity3d.ads.core.data.datasource.AdQualityVersionDataSource;
import com.unity3d.ads.core.data.datasource.AnalyticsDataSource;
import com.unity3d.ads.core.data.datasource.AndroidAdQualityVersionDataSource;
import com.unity3d.ads.core.data.datasource.AndroidAnalyticsDataSource;
import com.unity3d.ads.core.data.datasource.AndroidAppSetIdDataSource;
import com.unity3d.ads.core.data.datasource.AndroidCurrentActivityDataSource;
import com.unity3d.ads.core.data.datasource.AndroidDeveloperConsentDataSource;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidFIdDataSource;
import com.unity3d.ads.core.data.datasource.AndroidFIdExistenceDataSource;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;
import com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource;
import com.unity3d.ads.core.data.datasource.AndroidLegacyConfigStoreDataSource;
import com.unity3d.ads.core.data.datasource.AndroidLegacyUserConsentDataSource;
import com.unity3d.ads.core.data.datasource.AndroidLifecycleDataSource;
import com.unity3d.ads.core.data.datasource.AndroidLocalCacheDataSource;
import com.unity3d.ads.core.data.datasource.AndroidMediationDataSource;
import com.unity3d.ads.core.data.datasource.AndroidModuleInitParamsDataSource;
import com.unity3d.ads.core.data.datasource.AndroidPrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStoreDataSource;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.unity3d.ads.core.data.datasource.AndroidUnityBootConfigDataSource;
import com.unity3d.ads.core.data.datasource.AndroidUnityInfoDataSource;
import com.unity3d.ads.core.data.datasource.AppForegroundDurationObserver;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.datasource.CacheDataSource;
import com.unity3d.ads.core.data.datasource.CachedFIdDataSource;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.ads.core.data.datasource.DeveloperConsentDataSource;
import com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.FIdDataSource;
import com.unity3d.ads.core.data.datasource.FIdExistenceDataSource;
import com.unity3d.ads.core.data.datasource.FetchGLInfoDataMigration;
import com.unity3d.ads.core.data.datasource.ForegroundDurationReader;
import com.unity3d.ads.core.data.datasource.GoogleAppIdDataSource;
import com.unity3d.ads.core.data.datasource.InstallReferrerDataSource;
import com.unity3d.ads.core.data.datasource.LegacyUserConsentDataSource;
import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.datasource.MaxAdRevenueListener;
import com.unity3d.ads.core.data.datasource.MediationDataSource;
import com.unity3d.ads.core.data.datasource.ModuleInitParamsDataSource;
import com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.StoreDataSource;
import com.unity3d.ads.core.data.datasource.TcfDataSource;
import com.unity3d.ads.core.data.datasource.UnityBootConfigDataSource;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataStoreProvider;
import com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource;
import com.unity3d.ads.core.data.manager.AndroidOfferwallManager;
import com.unity3d.ads.core.data.manager.AndroidOmidManager;
import com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager;
import com.unity3d.ads.core.data.manager.AndroidSDKPropertiesManager;
import com.unity3d.ads.core.data.manager.AndroidStorageManager;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.manager.OmidManager;
import com.unity3d.ads.core.data.manager.OptimisticInitializationManager;
import com.unity3d.ads.core.data.manager.SDKPropertiesManager;
import com.unity3d.ads.core.data.manager.StorageManager;
import com.unity3d.ads.core.data.manager.TransactionEventManager;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.GatewayUrl;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.repository.AccelerometerRepository;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.AdRevenueRepository;
import com.unity3d.ads.core.data.repository.AndroidAdRepository;
import com.unity3d.ads.core.data.repository.AndroidAdRevenueRepository;
import com.unity3d.ads.core.data.repository.AndroidCacheRepository;
import com.unity3d.ads.core.data.repository.AndroidCampaignRepository;
import com.unity3d.ads.core.data.repository.AndroidDeveloperConsentRepository;
import com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository;
import com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.AndroidLegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.AndroidMediationRepository;
import com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository;
import com.unity3d.ads.core.data.repository.AndroidSessionRepository;
import com.unity3d.ads.core.data.repository.AndroidTcfRepository;
import com.unity3d.ads.core.data.repository.AndroidTransactionEventRepository;
import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeveloperConsentRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.LegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.data.repository.OpenMeasurementRepository;
import com.unity3d.ads.core.data.repository.OperativeEventRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.data.repository.TransactionEventRepository;
import com.unity3d.ads.core.domain.AdRefresh;
import com.unity3d.ads.core.domain.AndroidAdRefresh;
import com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken;
import com.unity3d.ads.core.domain.AndroidCacheAssets;
import com.unity3d.ads.core.domain.AndroidCacheWebViewAssets;
import com.unity3d.ads.core.domain.AndroidDeliverModuleConfigs;
import com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest;
import com.unity3d.ads.core.domain.AndroidGenerateByteStringId;
import com.unity3d.ads.core.domain.AndroidGetAdDataRefreshRequest;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerConfigRequest;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.unity3d.ads.core.domain.AndroidGetAdRequest;
import com.unity3d.ads.core.domain.AndroidGetAdRequestPolicy;
import com.unity3d.ads.core.domain.AndroidGetAdViewerRequest;
import com.unity3d.ads.core.domain.AndroidGetClientInfo;
import com.unity3d.ads.core.domain.AndroidGetInitModuleListeners;
import com.unity3d.ads.core.domain.AndroidGetInitializationCompletedRequest;
import com.unity3d.ads.core.domain.AndroidGetInitializationData;
import com.unity3d.ads.core.domain.AndroidGetInitializationRequest;
import com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload;
import com.unity3d.ads.core.domain.AndroidGetIsAdActivity;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.AndroidGetLifecycleFlow;
import com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken;
import com.unity3d.ads.core.domain.AndroidGetOpenGLRendererInfo;
import com.unity3d.ads.core.domain.AndroidGetSafeguardedInitializationPolicy;
import com.unity3d.ads.core.domain.AndroidGetSharedDataTimestamps;
import com.unity3d.ads.core.domain.AndroidGetUniversalRequestCommonAttributes;
import com.unity3d.ads.core.domain.AndroidGetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.AndroidGetUniversalRequestSharedData;
import com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase;
import com.unity3d.ads.core.domain.AndroidHandleFocusCounters;
import com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse;
import com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse;
import com.unity3d.ads.core.domain.AndroidHandleGatewayUniversalResponse;
import com.unity3d.ads.core.domain.AndroidHandleOpenUrl;
import com.unity3d.ads.core.domain.AndroidHttpClientProvider;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import com.unity3d.ads.core.domain.AndroidIntentCreation;
import com.unity3d.ads.core.domain.AndroidLoad;
import com.unity3d.ads.core.domain.AndroidRefresh;
import com.unity3d.ads.core.domain.AndroidRemoveUrlQuery;
import com.unity3d.ads.core.domain.AndroidScreenshotUploader;
import com.unity3d.ads.core.domain.AndroidSendAdViewerRequest;
import com.unity3d.ads.core.domain.AndroidSendDiagnosticEvent;
import com.unity3d.ads.core.domain.AndroidSendWebViewClientErrorDiagnostics;
import com.unity3d.ads.core.domain.AndroidShouldUseFastInit;
import com.unity3d.ads.core.domain.AndroidShouldUseLazyStaticDeviceInfo;
import com.unity3d.ads.core.domain.AndroidShow;
import com.unity3d.ads.core.domain.AndroidTestDataInfo;
import com.unity3d.ads.core.domain.AndroidTriggerInitializationCompletedRequest;
import com.unity3d.ads.core.domain.AndroidViewCapturer;
import com.unity3d.ads.core.domain.AndroidWarmNonInitSignals;
import com.unity3d.ads.core.domain.AwaitInitialization;
import com.unity3d.ads.core.domain.BuildHeaderBiddingToken;
import com.unity3d.ads.core.domain.CacheAssets;
import com.unity3d.ads.core.domain.CacheFile;
import com.unity3d.ads.core.domain.CacheWebViewAssets;
import com.unity3d.ads.core.domain.CheckForGameIdAndTestModeChanges;
import com.unity3d.ads.core.domain.CleanAssets;
import com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires;
import com.unity3d.ads.core.domain.CommonAwaitInitialization;
import com.unity3d.ads.core.domain.CommonCacheFile;
import com.unity3d.ads.core.domain.CommonCheckForGameIdAndTestModeChanges;
import com.unity3d.ads.core.domain.CommonCleanAssets;
import com.unity3d.ads.core.domain.CommonCreateFile;
import com.unity3d.ads.core.domain.CommonGetAdObject;
import com.unity3d.ads.core.domain.CommonGetAdPlayer;
import com.unity3d.ads.core.domain.CommonGetCacheDirectory;
import com.unity3d.ads.core.domain.CommonGetFileExtensionFromUrl;
import com.unity3d.ads.core.domain.CommonGetGameId;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.CommonGetInitializationState;
import com.unity3d.ads.core.domain.CommonGetIsFileCache;
import com.unity3d.ads.core.domain.CommonGetWebViewBridgeUseCase;
import com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.CommonMediationInfoConverter;
import com.unity3d.ads.core.domain.CommonMediationProviderParser;
import com.unity3d.ads.core.domain.CommonSafeCallbackInvoke;
import com.unity3d.ads.core.domain.CommonSetGameId;
import com.unity3d.ads.core.domain.CommonSetInitializationState;
import com.unity3d.ads.core.domain.CommonShouldAllowInitialization;
import com.unity3d.ads.core.domain.CommonTokenNumberProvider;
import com.unity3d.ads.core.domain.CommonValidateGameId;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.DeliverModuleConfigs;
import com.unity3d.ads.core.domain.ExecuteAdViewerRequest;
import com.unity3d.ads.core.domain.GetAdDataRefreshRequest;
import com.unity3d.ads.core.domain.GetAdObject;
import com.unity3d.ads.core.domain.GetAdPlayer;
import com.unity3d.ads.core.domain.GetAdPlayerConfigRequest;
import com.unity3d.ads.core.domain.GetAdRequest;
import com.unity3d.ads.core.domain.GetAdViewerRequest;
import com.unity3d.ads.core.domain.GetAssetFileName;
import com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetByteStringId;
import com.unity3d.ads.core.domain.GetCacheDirectory;
import com.unity3d.ads.core.domain.GetCachedAsset;
import com.unity3d.ads.core.domain.GetClientInfo;
import com.unity3d.ads.core.domain.GetFileExtensionFromUrl;
import com.unity3d.ads.core.domain.GetGameId;
import com.unity3d.ads.core.domain.GetHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetInitModuleListeners;
import com.unity3d.ads.core.domain.GetInitRequestPolicy;
import com.unity3d.ads.core.domain.GetInitializationCompletedRequest;
import com.unity3d.ads.core.domain.GetInitializationData;
import com.unity3d.ads.core.domain.GetInitializationRequest;
import com.unity3d.ads.core.domain.GetInitializationRequestPayload;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.GetIsFileCache;
import com.unity3d.ads.core.domain.GetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.GetLatestWebViewConfiguration;
import com.unity3d.ads.core.domain.GetLimitedSessionToken;
import com.unity3d.ads.core.domain.GetOpenGLRendererInfo;
import com.unity3d.ads.core.domain.GetOperativeEventRequestPolicy;
import com.unity3d.ads.core.domain.GetOtherRequestPolicy;
import com.unity3d.ads.core.domain.GetPrivacyUpdateRequest;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetSafeguardedInitializationPolicy;
import com.unity3d.ads.core.domain.GetSharedDataTimestamps;
import com.unity3d.ads.core.domain.GetUniversalRequestCommonAttributes;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.GetUniversalRequestSharedData;
import com.unity3d.ads.core.domain.GetWebViewBridgeUseCase;
import com.unity3d.ads.core.domain.HandleDebugSettings;
import com.unity3d.ads.core.domain.HandleGatewayAdResponse;
import com.unity3d.ads.core.domain.HandleGatewayInitializationResponse;
import com.unity3d.ads.core.domain.HandleGatewayUniversalResponse;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.HandleOpenUrl;
import com.unity3d.ads.core.domain.HttpClientProvider;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.IntentCreation;
import com.unity3d.ads.core.domain.IsCronetFallbackAvailable;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.Load;
import com.unity3d.ads.core.domain.MediationInfoConverter;
import com.unity3d.ads.core.domain.MediationProviderParser;
import com.unity3d.ads.core.domain.Refresh;
import com.unity3d.ads.core.domain.RemoveUrlQuery;
import com.unity3d.ads.core.domain.SafeCallbackInvoke;
import com.unity3d.ads.core.domain.SendAdViewerRequest;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.SendPrivacyUpdateRequest;
import com.unity3d.ads.core.domain.SendWebViewClientErrorDiagnostics;
import com.unity3d.ads.core.domain.SetGameId;
import com.unity3d.ads.core.domain.SetInitializationState;
import com.unity3d.ads.core.domain.ShouldAllowInitialization;
import com.unity3d.ads.core.domain.ShouldUseFastInit;
import com.unity3d.ads.core.domain.ShouldUseLazyStaticDeviceInfo;
import com.unity3d.ads.core.domain.Show;
import com.unity3d.ads.core.domain.TokenNumberProvider;
import com.unity3d.ads.core.domain.TriggerInitializationCompletedRequest;
import com.unity3d.ads.core.domain.TriggerInitializeListener;
import com.unity3d.ads.core.domain.ValidateExtrasSize;
import com.unity3d.ads.core.domain.ValidateGameId;
import com.unity3d.ads.core.domain.WarmNonInitSignals;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import com.unity3d.ads.core.domain.adload.AndroidWebViewLessLoadStrategy;
import com.unity3d.ads.core.domain.adload.DisabledPreShowStrategy;
import com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy;
import com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy;
import com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy;
import com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy;
import com.unity3d.ads.core.domain.adload.WebViewLessLoadStrategy;
import com.unity3d.ads.core.domain.adquality.AndroidInitializeAdQuality;
import com.unity3d.ads.core.domain.adquality.AndroidUpdateAdQualitySessionToken;
import com.unity3d.ads.core.domain.adquality.InitializeAdQuality;
import com.unity3d.ads.core.domain.adquality.UpdateAdQualitySessionToken;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.domain.billing.CommonProductDetailsFetcher;
import com.unity3d.ads.core.domain.billing.IsBillingClientAvailable;
import com.unity3d.ads.core.domain.billing.ProductDetailsFetcher;
import com.unity3d.ads.core.domain.billing.ProductDetailsFetcherWithFallback;
import com.unity3d.ads.core.domain.capability.AndroidGatherQuickCapabilities;
import com.unity3d.ads.core.domain.capability.ClassPresenceCapabilitiesChecker;
import com.unity3d.ads.core.domain.capability.GatherQuickCapabilities;
import com.unity3d.ads.core.domain.capability.WorkManagerCapabilitiesChecker;
import com.unity3d.ads.core.domain.coherence.AndroidCoherenceLibraryManager;
import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;
import com.unity3d.ads.core.domain.events.AdRevenueObserver;
import com.unity3d.ads.core.domain.events.AndroidGetAdRevenueEventData;
import com.unity3d.ads.core.domain.events.AndroidGetTransactionData;
import com.unity3d.ads.core.domain.events.AndroidHandleGatewayEventResponse;
import com.unity3d.ads.core.domain.events.CommonGetTransactionRequest;
import com.unity3d.ads.core.domain.events.CommonUniversalRequestTtlValidator;
import com.unity3d.ads.core.domain.events.DiagnosticEventObserver;
import com.unity3d.ads.core.domain.events.EventObservers;
import com.unity3d.ads.core.domain.events.GetAdRevenueEventData;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventBatchRequest;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.domain.events.GetOperativeEventRequest;
import com.unity3d.ads.core.domain.events.GetTransactionData;
import com.unity3d.ads.core.domain.events.GetTransactionRequest;
import com.unity3d.ads.core.domain.events.HandleAdRevenueEvent;
import com.unity3d.ads.core.domain.events.HandleGatewayEventResponse;
import com.unity3d.ads.core.domain.events.LifecycleEventObserver;
import com.unity3d.ads.core.domain.events.MaxAdRevenueCommunicatorProxyFactory;
import com.unity3d.ads.core.domain.events.MaxAdRevenueObserver;
import com.unity3d.ads.core.domain.events.OperativeEventObserver;
import com.unity3d.ads.core.domain.events.TransactionEventObserver;
import com.unity3d.ads.core.domain.events.UniversalRequestEventSender;
import com.unity3d.ads.core.domain.events.UniversalRequestTtlValidator;
import com.unity3d.ads.core.domain.offerwall.GetIsOfferwallAdReady;
import com.unity3d.ads.core.domain.offerwall.LoadOfferwallAd;
import com.unity3d.ads.core.domain.om.AndroidInitializeOMSDK;
import com.unity3d.ads.core.domain.om.AndroidOmFinishSession;
import com.unity3d.ads.core.domain.om.AndroidOmImpressionOccurred;
import com.unity3d.ads.core.domain.om.AndroidOmInteraction;
import com.unity3d.ads.core.domain.om.AndroidOmStartSession;
import com.unity3d.ads.core.domain.om.CommonGetOmData;
import com.unity3d.ads.core.domain.om.CommonIsOMActivated;
import com.unity3d.ads.core.domain.om.GetOmData;
import com.unity3d.ads.core.domain.om.InitializeOMSDK;
import com.unity3d.ads.core.domain.om.IsOMActivated;
import com.unity3d.ads.core.domain.om.OmFinishSession;
import com.unity3d.ads.core.domain.om.OmImpressionOccurred;
import com.unity3d.ads.core.domain.privacy.DeveloperConsentFlattenerRulesUseCase;
import com.unity3d.ads.core.domain.privacy.FlattenerRulesUseCase;
import com.unity3d.ads.core.domain.privacy.LegacyUserConsentFlattenerRulesUseCase;
import com.unity3d.ads.core.domain.work.BackgroundWorker;
import com.unity3d.ads.core.domain.work.DiagnosticEventRequestWorkModifier;
import com.unity3d.ads.core.domain.work.DownloadPriorityQueue;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.core.log.UnityLogger;
import com.unity3d.ads.core.utils.CommonCoroutineTimer;
import com.unity3d.ads.core.utils.CoroutineTimer;
import com.unity3d.ads.gatewayclient.AndroidRequestUrlFactory;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestUrlFactory;
import com.unity3d.services.SDKErrorHandler;
import com.unity3d.services.ads.offerwall.OfferwallAdapterBridge;
import com.unity3d.services.core.device.VolumeChange;
import com.unity3d.services.core.device.VolumeChangeContentObserver;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.fid.Constants;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.network.core.CronetEngineBuilderFactory;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import com.unity3d.services.core.reflection.AppLovinCommunicatorBridge;
import com.unity3d.services.store.StoreMonitor;
import com.unity3d.services.store.core.GatewayStoreExceptionHandler;
import com.unity3d.services.store.core.StoreExceptionHandler;
import com.unity3d.services.store.gpbl.bridges.billingclient.BillingClientAdapter;
import com.unity3d.services.store.gpbl.bridges.billingclient.BillingClientAdapterFactory;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.m;
import ug.a0;
import ug.b0;
import ug.c0;
import ug.e0;
import ug.i1;
import ug.y;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ServiceProvider implements IServiceProvider {
    public static final String CDN_CREATIVES_HOST = "cdn-creatives-cf-prd.acquire.unity3dusercontent.com";
    public static final int CDN_CREATIVES_PORT = 443;
    public static final String DATA_STORE_GATEWAY_CACHE = "gateway_cache.pb";
    public static final String DATA_STORE_GL_INFO = "glinfo.pb";
    public static final String DATA_STORE_IAP_TRANSACTION = "iap_transaction.pb";
    public static final String DATA_STORE_NATIVE_CONFIG = "native_configuration.pb";
    public static final String DATA_STORE_PRIVACY = "privacy.pb";
    public static final String DATA_STORE_PRIVACY_FSM = "privacy_fsm.pb";
    public static final String DATA_STORE_UNIVERSAL_REQUEST = "universal_request.pb";
    public static final String DATA_STORE_WEBVIEW_CONFIG = "webview_config.pb";
    public static final String DEFAULT_DISPATCHER = "default_dispatcher";
    public static final int DEFAULT_WEBVIEW_POOL_SIZE = 2;
    public static final String DEV_CONSENT_PRIVACY_RULES = "dev_consent_privacy_rules";
    public static final String DIAGNOSTICS_EVENT_SENDER = "diagnostics";
    public static final String GATEWAY_HOST = "gateway.unityads.unity3d.com";
    public static final int GATEWAY_PORT = 443;
    public static final long HTTP_CACHE_DISK_SIZE = 20971520;
    public static final long HTTP_CLIENT_FETCH_TIMEOUT = 500;
    public static final ServiceProvider INSTANCE;
    public static final String IO_DISPATCHER = "io_dispatcher";
    public static final String LEGACY_PRIVACY_RULES = "legacy_privacy_rules";
    public static final String MAIN_DISPATCHER = "main_dispatcher";
    public static final String NAMED_AD_REQ = "ad_req";
    public static final String NAMED_COHERENCE_SCOPE = "coherence_scope";
    public static final String NAMED_DEVICE_INFO_SCOPE = "device_info_scope";
    public static final String NAMED_GET_TOKEN_SCOPE = "get_token_scope";
    public static final String NAMED_ILRD_SCOPE = "ilrd_scope";
    public static final String NAMED_INIT_REQ = "init_req";
    public static final String NAMED_INIT_SCOPE = "init_scope";
    public static final String NAMED_LIFECYCLE_SCOPE = "lifecycle_scope";
    public static final String NAMED_LOAD_SCOPE = "load_scope";
    public static final String NAMED_LOCAL = "local";
    public static final String NAMED_OFFERWALL_SCOPE = "offerwall_scope";
    public static final String NAMED_OMID_SCOPE = "omid_scope";
    public static final String NAMED_OPERATIVE_REQ = "op_event_req";
    public static final String NAMED_OPTIMISTIC_SCOPE = "optimistic_scope";
    public static final String NAMED_OTHER_REQ = "other_req";
    public static final String NAMED_PUBLIC_JOB = "public_job";
    public static final String NAMED_REMOTE = "remote";
    public static final String NAMED_SDK = "sdk";
    public static final String NAMED_SHOW_SCOPE = "show_scope";
    public static final String NAMED_TRANSACTION_SCOPE = "transaction_scope";
    public static final String OPERATIVE_EVENT_SENDER = "operative";
    public static final String PREF_GL_INFO = "glinfo";
    public static final String UNIVERSAL_EVENT_SENDER = "universal";
    private static final IServicesRegistry serviceRegistry;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NativeConfigurationOuterClass.PreShowWebViewStrategy.values().length];
            try {
                iArr[NativeConfigurationOuterClass.PreShowWebViewStrategy.PRE_SHOW_WEB_VIEW_STRATEGY_EAGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NativeConfigurationOuterClass.PreShowWebViewStrategy.PRE_SHOW_WEB_VIEW_STRATEGY_POOL_ACQUIRE_AT_SHOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NativeConfigurationOuterClass.PreShowWebViewStrategy.PRE_SHOW_WEB_VIEW_STRATEGY_POOL_PRELOAD_ON_LOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        ServiceProvider serviceProvider = new ServiceProvider();
        INSTANCE = serviceProvider;
        serviceRegistry = serviceProvider.initialize();
    }

    private ServiceProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r initialize$lambda$246(final ServicesRegistry registry) {
        m.f(registry, "$this$registry");
        final UnityAdsModule unityAdsModule = new UnityAdsModule();
        registry.updateService(new ServiceKey("", d0.a(Context.class)), ServiceFactoryKt.factoryOf(new e(23)));
        final int i4 = 0;
        registry.updateService(new ServiceKey(MAIN_DISPATCHER, d0.a(y.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.c
            @Override // kg.a
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return unityAdsModule.mainDispatcher();
                    case 1:
                        return unityAdsModule.publicJsonStorage();
                    case 2:
                        return unityAdsModule.defaultDispatcher();
                    case 3:
                        return unityAdsModule.privateJsonStorage();
                    case 4:
                        return unityAdsModule.memoryJsonStorage();
                    case 5:
                        return unityAdsModule.defaultNativeConfiguration();
                    case 6:
                        return unityAdsModule.ioDispatcher();
                    default:
                        return unityAdsModule.sdkDispatchers();
                }
            }
        }));
        final int i10 = 2;
        registry.updateService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.c
            @Override // kg.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return unityAdsModule.mainDispatcher();
                    case 1:
                        return unityAdsModule.publicJsonStorage();
                    case 2:
                        return unityAdsModule.defaultDispatcher();
                    case 3:
                        return unityAdsModule.privateJsonStorage();
                    case 4:
                        return unityAdsModule.memoryJsonStorage();
                    case 5:
                        return unityAdsModule.defaultNativeConfiguration();
                    case 6:
                        return unityAdsModule.ioDispatcher();
                    default:
                        return unityAdsModule.sdkDispatchers();
                }
            }
        }));
        final int i11 = 6;
        registry.updateService(new ServiceKey(IO_DISPATCHER, d0.a(y.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.c
            @Override // kg.a
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return unityAdsModule.mainDispatcher();
                    case 1:
                        return unityAdsModule.publicJsonStorage();
                    case 2:
                        return unityAdsModule.defaultDispatcher();
                    case 3:
                        return unityAdsModule.privateJsonStorage();
                    case 4:
                        return unityAdsModule.memoryJsonStorage();
                    case 5:
                        return unityAdsModule.defaultNativeConfiguration();
                    case 6:
                        return unityAdsModule.ioDispatcher();
                    default:
                        return unityAdsModule.sdkDispatchers();
                }
            }
        }));
        final int i12 = 7;
        registry.updateService(new ServiceKey("", d0.a(ISDKDispatchers.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.c
            @Override // kg.a
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return unityAdsModule.mainDispatcher();
                    case 1:
                        return unityAdsModule.publicJsonStorage();
                    case 2:
                        return unityAdsModule.defaultDispatcher();
                    case 3:
                        return unityAdsModule.privateJsonStorage();
                    case 4:
                        return unityAdsModule.memoryJsonStorage();
                    case 5:
                        return unityAdsModule.defaultNativeConfiguration();
                    case 6:
                        return unityAdsModule.ioDispatcher();
                    default:
                        return unityAdsModule.sdkDispatchers();
                }
            }
        }));
        final int i13 = 11;
        registry.updateService(new ServiceKey(NAMED_INIT_SCOPE, d0.a(c0.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i14 = 12;
        registry.updateService(new ServiceKey(NAMED_LOAD_SCOPE, d0.a(c0.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i14) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i15 = 13;
        registry.updateService(new ServiceKey(NAMED_SHOW_SCOPE, d0.a(c0.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i15) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i16 = 14;
        registry.updateService(new ServiceKey(NAMED_TRANSACTION_SCOPE, d0.a(c0.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i16) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i17 = 15;
        registry.updateService(new ServiceKey(NAMED_ILRD_SCOPE, d0.a(c0.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i17) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i18 = 5;
        registry.updateService(new ServiceKey(NAMED_LIFECYCLE_SCOPE, d0.a(c0.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i18) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i19 = 16;
        registry.updateService(new ServiceKey(NAMED_GET_TOKEN_SCOPE, d0.a(c0.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i19) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i20 = 17;
        registry.updateService(new ServiceKey(NAMED_OFFERWALL_SCOPE, d0.a(c0.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i20) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i21 = 18;
        registry.updateService(new ServiceKey(NAMED_COHERENCE_SCOPE, d0.a(c0.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i21) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i22 = 19;
        registry.updateService(new ServiceKey(NAMED_OMID_SCOPE, d0.a(c0.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i22) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i23 = 20;
        registry.updateService(new ServiceKey(NAMED_PUBLIC_JOB, d0.a(i1.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i23) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i24 = 11;
        registry.updateService(new ServiceKey(DATA_STORE_GATEWAY_CACHE, d0.a(ByteStringDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i24) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i25 = 21;
        registry.updateService(new ServiceKey(DATA_STORE_PRIVACY, d0.a(w3.g.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i25) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i26 = 0;
        registry.updateService(new ServiceKey(DATA_STORE_PRIVACY, d0.a(ByteStringDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i26) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i27 = 1;
        registry.updateService(new ServiceKey(DATA_STORE_PRIVACY_FSM, d0.a(w3.g.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i27) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i28 = 2;
        registry.updateService(new ServiceKey(DATA_STORE_PRIVACY_FSM, d0.a(ByteStringDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i28) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i29 = 3;
        registry.updateService(new ServiceKey(DATA_STORE_NATIVE_CONFIG, d0.a(w3.g.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i29) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i30 = 4;
        registry.updateService(new ServiceKey(DATA_STORE_NATIVE_CONFIG, d0.a(ByteStringDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i30) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i31 = 6;
        registry.updateService(new ServiceKey(DATA_STORE_GL_INFO, d0.a(w3.g.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i31) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i32 = 7;
        registry.updateService(new ServiceKey(DATA_STORE_GL_INFO, d0.a(ByteStringDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i32) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i33 = 23;
        registry.updateService(new ServiceKey("", d0.a(UniversalRequestDataStoreProvider.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i33) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i34 = 8;
        registry.updateService(new ServiceKey(DATA_STORE_IAP_TRANSACTION, d0.a(w3.g.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i34) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i35 = 9;
        registry.updateService(new ServiceKey(DATA_STORE_IAP_TRANSACTION, d0.a(ByteStringDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i35) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i36 = 10;
        registry.updateService(new ServiceKey(DATA_STORE_WEBVIEW_CONFIG, d0.a(w3.g.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.b
            @Override // kg.a
            public final Object invoke() {
                switch (i36) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$18(unityAdsModule, registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$19(unityAdsModule, registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$20(unityAdsModule, registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$21(unityAdsModule, registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$22(unityAdsModule, registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$10(unityAdsModule, registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$23(unityAdsModule, registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$24(unityAdsModule, registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$26(unityAdsModule, registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$27(unityAdsModule, registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$28(unityAdsModule, registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$5(unityAdsModule, registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$6(unityAdsModule, registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$7(unityAdsModule, registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$8(unityAdsModule, registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$9(unityAdsModule, registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$11(unityAdsModule, registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$12(unityAdsModule, registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$13(unityAdsModule, registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$14(unityAdsModule, registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$15(unityAdsModule, registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$17(unityAdsModule, registry);
                }
            }
        }));
        final int i37 = 1;
        registry.updateService(new ServiceKey("PUBLIC", d0.a(JsonStorage.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.c
            @Override // kg.a
            public final Object invoke() {
                switch (i37) {
                    case 0:
                        return unityAdsModule.mainDispatcher();
                    case 1:
                        return unityAdsModule.publicJsonStorage();
                    case 2:
                        return unityAdsModule.defaultDispatcher();
                    case 3:
                        return unityAdsModule.privateJsonStorage();
                    case 4:
                        return unityAdsModule.memoryJsonStorage();
                    case 5:
                        return unityAdsModule.defaultNativeConfiguration();
                    case 6:
                        return unityAdsModule.ioDispatcher();
                    default:
                        return unityAdsModule.sdkDispatchers();
                }
            }
        }));
        final int i38 = 3;
        registry.updateService(new ServiceKey("PRIVATE", d0.a(JsonStorage.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.c
            @Override // kg.a
            public final Object invoke() {
                switch (i38) {
                    case 0:
                        return unityAdsModule.mainDispatcher();
                    case 1:
                        return unityAdsModule.publicJsonStorage();
                    case 2:
                        return unityAdsModule.defaultDispatcher();
                    case 3:
                        return unityAdsModule.privateJsonStorage();
                    case 4:
                        return unityAdsModule.memoryJsonStorage();
                    case 5:
                        return unityAdsModule.defaultNativeConfiguration();
                    case 6:
                        return unityAdsModule.ioDispatcher();
                    default:
                        return unityAdsModule.sdkDispatchers();
                }
            }
        }));
        final int i39 = 4;
        registry.updateService(new ServiceKey("MEMORY", d0.a(JsonStorage.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.c
            @Override // kg.a
            public final Object invoke() {
                switch (i39) {
                    case 0:
                        return unityAdsModule.mainDispatcher();
                    case 1:
                        return unityAdsModule.publicJsonStorage();
                    case 2:
                        return unityAdsModule.defaultDispatcher();
                    case 3:
                        return unityAdsModule.privateJsonStorage();
                    case 4:
                        return unityAdsModule.memoryJsonStorage();
                    case 5:
                        return unityAdsModule.defaultNativeConfiguration();
                    case 6:
                        return unityAdsModule.ioDispatcher();
                    default:
                        return unityAdsModule.sdkDispatchers();
                }
            }
        }));
        final int i40 = 5;
        registry.updateService(new ServiceKey("", d0.a(NativeConfigurationOuterClass.NativeConfiguration.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.c
            @Override // kg.a
            public final Object invoke() {
                switch (i40) {
                    case 0:
                        return unityAdsModule.mainDispatcher();
                    case 1:
                        return unityAdsModule.publicJsonStorage();
                    case 2:
                        return unityAdsModule.defaultDispatcher();
                    case 3:
                        return unityAdsModule.privateJsonStorage();
                    case 4:
                        return unityAdsModule.memoryJsonStorage();
                    case 5:
                        return unityAdsModule.defaultNativeConfiguration();
                    case 6:
                        return unityAdsModule.ioDispatcher();
                    default:
                        return unityAdsModule.sdkDispatchers();
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(CronetEngineBuilderFactory.class)), j5.z(new e(3)));
        registry.updateService(new ServiceKey("", d0.a(IsCronetFallbackAvailable.class)), j5.z(new e(4)));
        final int i41 = 25;
        registry.updateService(new ServiceKey("", d0.a(HttpClientProvider.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i41) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i42 = 26;
        registry.updateService(new ServiceKey("", d0.a(HttpClient.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i42) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i43 = 27;
        registry.updateService(new ServiceKey("", d0.a(MediationTraitsMetadataReader.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i43) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i44 = 28;
        registry.updateService(new ServiceKey("", d0.a(GatherQuickCapabilities.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i44) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(TcfDataSource.class)), j5.z(new e(5)));
        final int i45 = 0;
        registry.updateService(new ServiceKey("", d0.a(TcfRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i45) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i46 = 1;
        registry.updateService(new ServiceKey("", d0.a(AndroidManifestIntPropertyReader.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i46) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i47 = 2;
        registry.updateService(new ServiceKey("", d0.a(AndroidManifestStringPropertyReader.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i47) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(GatewayUrl.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.ServiceProvider$initialize$1$44
            @Override // kg.a
            public /* bridge */ /* synthetic */ Object invoke() {
                return GatewayUrl.m142boximpl(m163invokeBZg6m_U());
            }

            /* JADX INFO: renamed from: invoke-BZg6m_U, reason: not valid java name */
            public final String m163invokeBZg6m_U() {
                return ServiceProviderKt.provideGatewayUrl((AndroidManifestStringPropertyReader) registry.resolveService(new ServiceKey("", d0.a(AndroidManifestStringPropertyReader.class))));
            }
        }));
        final int i48 = 3;
        registry.updateService(new ServiceKey("", d0.a(AndroidTestDataInfo.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i48) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i49 = 4;
        registry.updateService(new ServiceKey("", d0.a(GameServerIdReader.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i49) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i50 = 5;
        registry.updateService(new ServiceKey("", d0.a(StoreDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i50) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(AnalyticsDataSource.class)), j5.z(new e(6)));
        final int i51 = 6;
        registry.updateService(new ServiceKey("", d0.a(DeveloperConsentDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i51) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i52 = 7;
        registry.updateService(new ServiceKey("", d0.a(DynamicDeviceInfoDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i52) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i53 = 8;
        registry.updateService(new ServiceKey("", d0.a(LegacyUserConsentDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i53) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(LifecycleDataSource.class)), j5.z(new e(7)));
        final int i54 = 10;
        registry.updateService(new ServiceKey("", d0.a(CurrentActivityDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i54) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i55 = 11;
        registry.updateService(new ServiceKey("", d0.a(ForegroundDurationReader.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i55) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i56 = 12;
        registry.updateService(new ServiceKey(NAMED_LOCAL, d0.a(CacheDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i56) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(CreateFile.class)), j5.z(new e(8)));
        final int i57 = 13;
        registry.updateService(new ServiceKey("", d0.a(GetFileExtensionFromUrl.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i57) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(RemoveUrlQuery.class)), j5.z(new e(9)));
        final int i58 = 14;
        registry.updateService(new ServiceKey("", d0.a(MediationDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i58) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i59 = 15;
        registry.updateService(new ServiceKey("", d0.a(PrivacyDeviceInfoDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i59) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i60 = 17;
        registry.updateService(new ServiceKey(NAMED_REMOTE, d0.a(CacheDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i60) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i61 = 18;
        registry.updateService(new ServiceKey("", d0.a(StaticDeviceInfoDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i61) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i62 = 19;
        registry.updateService(new ServiceKey(PREF_GL_INFO, d0.a(w3.e.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i62) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i63 = 20;
        registry.updateService(new ServiceKey("", d0.a(UniversalRequestDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i63) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i64 = 21;
        registry.updateService(new ServiceKey("", d0.a(WebviewConfigurationDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i64) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(OmidManager.class)), j5.z(new e(11)));
        registry.updateService(new ServiceKey("", d0.a(SDKPropertiesManager.class)), j5.z(new e(12)));
        registry.updateService(new ServiceKey("", d0.a(StorageManager.class)), j5.z(new e(13)));
        final int i65 = 22;
        registry.updateService(new ServiceKey(NAMED_OPTIMISTIC_SCOPE, d0.a(c0.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i65) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i66 = 24;
        registry.updateService(new ServiceKey(NAMED_DEVICE_INFO_SCOPE, d0.a(c0.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i66) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i67 = 25;
        registry.updateService(new ServiceKey("", d0.a(WarmNonInitSignals.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i67) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i68 = 26;
        registry.updateService(new ServiceKey("", d0.a(OptimisticInitializationManager.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i68) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i69 = 27;
        registry.updateService(new ServiceKey("", d0.a(BillingClientAdapter.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i69) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i70 = 28;
        registry.updateService(new ServiceKey("", d0.a(ProductDetailsFetcher.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i70) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i71 = 29;
        registry.updateService(new ServiceKey("", d0.a(TransactionEventManager.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i71) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(AdRepository.class)), j5.z(new e(14)));
        final int i72 = 0;
        registry.updateService(new ServiceKey("", d0.a(CacheRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i72) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(GetCacheDirectory.class)), j5.z(new e(15)));
        registry.updateService(new ServiceKey("", d0.a(GetAssetFileName.class)), j5.z(new e(16)));
        final int i73 = 2;
        registry.updateService(new ServiceKey("", d0.a(CampaignRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i73) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i74 = 3;
        registry.updateService(new ServiceKey("", d0.a(DeveloperConsentRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i74) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i75 = 4;
        registry.updateService(new ServiceKey("", d0.a(DeviceInfoRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i75) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i76 = 5;
        registry.updateService(new ServiceKey("", d0.a(DiagnosticEventRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i76) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i77 = 6;
        registry.updateService(new ServiceKey("", d0.a(LegacyUserConsentRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i77) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(MediationProviderParser.class)), j5.z(new e(17)));
        final int i78 = 7;
        registry.updateService(new ServiceKey("", d0.a(MediationInfoConverter.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i78) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i79 = 8;
        registry.updateService(new ServiceKey("", d0.a(MediationRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i79) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i80 = 10;
        registry.updateService(new ServiceKey("", d0.a(OpenMeasurementRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i80) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i81 = 11;
        registry.updateService(new ServiceKey("", d0.a(SessionRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i81) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(TransactionEventRepository.class)), j5.z(new e(18)));
        registry.updateService(new ServiceKey("", d0.a(AdRevenueRepository.class)), j5.z(new e(19)));
        registry.updateService(new ServiceKey("", d0.a(OperativeEventRepository.class)), j5.z(new e(20)));
        final int i82 = 12;
        registry.updateService(new ServiceKey("", d0.a(ExecuteAdViewerRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i82) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(GetByteStringId.class)), j5.z(new e(21)));
        final int i83 = 13;
        registry.updateService(new ServiceKey("", d0.a(AndroidScreenshotUploader.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i83) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i84 = 14;
        registry.updateService(new ServiceKey("", d0.a(WebViewScreenCapture.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i84) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(IntentCreation.class)), ServiceFactoryKt.factoryOf(new e(22)));
        final int i85 = 16;
        registry.updateService(new ServiceKey("", d0.a(HandleOpenUrl.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i85) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i86 = 17;
        registry.updateService(new ServiceKey("", d0.a(Refresh.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i86) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i87 = 18;
        registry.updateService(new ServiceKey("", d0.a(SendAdViewerRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i87) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i88 = 19;
        registry.updateService(new ServiceKey("", d0.a(CacheAssets.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i88) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i89 = 13;
        registry.updateService(new ServiceKey("", d0.a(AdRefresh.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i89) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i90 = 23;
        registry.updateService(new ServiceKey("", d0.a(SendDiagnosticEvent.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i90) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i91 = 1;
        registry.updateService(new ServiceKey("", d0.a(SendWebViewClientErrorDiagnostics.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i91) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i92 = 10;
        registry.updateService(new ServiceKey("", d0.a(Show.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i92) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i93 = 21;
        registry.updateService(new ServiceKey("", d0.a(CacheFile.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i93) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i94 = 28;
        registry.updateService(new ServiceKey("", d0.a(CleanAssets.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i94) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i95 = 8;
        registry.updateService(new ServiceKey("", d0.a(GetAdObject.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i95) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i96 = 16;
        registry.updateService(new ServiceKey("", d0.a(GetHeaderBiddingToken.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i96) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i97 = 26;
        registry.updateService(new ServiceKey("", d0.a(BuildHeaderBiddingToken.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i97) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i98 = 6;
        registry.updateService(new ServiceKey("", d0.a(TokenNumberProvider.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i98) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i99 = 21;
        registry.updateService(new ServiceKey("", d0.a(GetInitializationData.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i99) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i100 = 24;
        registry.updateService(new ServiceKey("", d0.a(MediationInitBlobMetadataReader.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i100) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i101 = 29;
        registry.updateService(new ServiceKey("", d0.a(GetInitializationRequestPayload.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i101) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i102 = 9;
        registry.updateService(new ServiceKey("", d0.a(GetInitializationState.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i102) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i103 = 16;
        registry.updateService(new ServiceKey("", d0.a(GetIsFileCache.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i103) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i104 = 23;
        registry.updateService(new ServiceKey("", d0.a(SetInitializationState.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.f
            @Override // kg.a
            public final Object invoke() {
                switch (i104) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$40(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$41(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$42(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$43(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$44(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$45(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$47(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$48(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$49(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$114(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$51(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$53(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$54(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$56(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$58(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$59(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$115(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$60(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$61(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$62(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$63(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$64(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$68(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$116(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$69(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$70(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$71(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$72(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$73(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$74(registry);
                }
            }
        }));
        final int i105 = 1;
        registry.updateService(new ServiceKey(NAMED_AD_REQ, d0.a(GetRequestPolicy.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i105) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i106 = 9;
        registry.updateService(new ServiceKey("", d0.a(GetAdDataRefreshRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i106) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i107 = 15;
        registry.updateService(new ServiceKey("", d0.a(GetAdViewerRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i107) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i108 = 20;
        registry.updateService(new ServiceKey("", d0.a(GetAdPlayerConfigRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i108) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i109 = 21;
        registry.updateService(new ServiceKey("", d0.a(AndroidGetAdPlayerContext.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i109) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i110 = 22;
        registry.updateService(new ServiceKey("", d0.a(GetAdRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i110) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i111 = 23;
        registry.updateService(new ServiceKey("", d0.a(GetClientInfo.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i111) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i112 = 24;
        registry.updateService(new ServiceKey("", d0.a(GetInitializationCompletedRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i112) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i113 = 25;
        registry.updateService(new ServiceKey("", d0.a(GetInitializationRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i113) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i114 = 26;
        registry.updateService(new ServiceKey("", d0.a(GetLimitedSessionToken.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i114) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i115 = 27;
        registry.updateService(new ServiceKey("", d0.a(GetOpenGLRendererInfo.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i115) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i116 = 28;
        registry.updateService(new ServiceKey("", d0.a(GetSharedDataTimestamps.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i116) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i117 = 29;
        registry.updateService(new ServiceKey("", d0.a(GetUniversalRequestCommonAttributes.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.g
            @Override // kg.a
            public final Object invoke() {
                switch (i117) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$76(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$117(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$79(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$80(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$81(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$82(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$83(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$85(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$86(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$118(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$87(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$88(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$92(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$94(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$95(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$119(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$97(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$98(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$99(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$100(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$120(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$121(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$122(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$123(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$124(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$125(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$126(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$127(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$128(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$129(registry);
                }
            }
        }));
        final int i118 = 0;
        registry.updateService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i118) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i119 = 1;
        registry.updateService(new ServiceKey("", d0.a(GetUniversalRequestSharedData.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i119) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i120 = 2;
        registry.updateService(new ServiceKey("", d0.a(GetCachedAsset.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i120) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i121 = 3;
        registry.updateService(new ServiceKey("", d0.a(GetWebViewBridgeUseCase.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i121) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i122 = 4;
        registry.updateService(new ServiceKey(NAMED_INIT_REQ, d0.a(GetRequestPolicy.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i122) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i123 = 5;
        registry.updateService(new ServiceKey("", d0.a(GetLatestWebViewConfiguration.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i123) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i124 = 6;
        registry.updateService(new ServiceKey(NAMED_OPERATIVE_REQ, d0.a(GetRequestPolicy.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i124) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i125 = 7;
        registry.updateService(new ServiceKey(NAMED_OTHER_REQ, d0.a(GetRequestPolicy.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i125) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i126 = 8;
        registry.updateService(new ServiceKey("", d0.a(GetPrivacyUpdateRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i126) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i127 = 9;
        registry.updateService(new ServiceKey("", d0.a(GetInitModuleListeners.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i127) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i128 = 10;
        registry.updateService(new ServiceKey("", d0.a(GetIsModulesInitEnabled.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i128) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i129 = 11;
        registry.updateService(new ServiceKey("", d0.a(DeliverModuleConfigs.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i129) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i130 = 12;
        registry.updateService(new ServiceKey("", d0.a(HandleGatewayInitializationResponse.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i130) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i131 = 14;
        registry.updateService(new ServiceKey("", d0.a(UpdateAdQualitySessionToken.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i131) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i132 = 15;
        registry.updateService(new ServiceKey("", d0.a(HandleGatewayUniversalResponse.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i132) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i133 = 16;
        registry.updateService(new ServiceKey("", d0.a(WebViewProbe.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i133) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i134 = 17;
        registry.updateService(new ServiceKey("", d0.a(InitializeBoldSDK.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i134) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i135 = 18;
        registry.updateService(new ServiceKey("", d0.a(LegacyShowUseCase.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i135) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i136 = 19;
        registry.updateService(new ServiceKey("", d0.a(SendPrivacyUpdateRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i136) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i137 = 20;
        registry.updateService(new ServiceKey("", d0.a(TriggerInitializationCompletedRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i137) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i138 = 21;
        registry.updateService(new ServiceKey("", d0.a(TriggerInitializeListener.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i138) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i139 = 22;
        registry.updateService(new ServiceKey("", d0.a(DiagnosticEventObserver.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i139) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i140 = 24;
        registry.updateService(new ServiceKey("", d0.a(EventObservers.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i140) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i141 = 25;
        registry.updateService(new ServiceKey("", d0.a(GetTransactionData.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i141) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i142 = 26;
        registry.updateService(new ServiceKey("", d0.a(GetTransactionRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i142) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(GetAdRevenueEventData.class)), j5.z(new e(24)));
        final int i143 = 27;
        registry.updateService(new ServiceKey("", d0.a(HandleAdRevenueEvent.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i143) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(GetDiagnosticEventBatchRequest.class)), j5.z(new e(25)));
        final int i144 = 28;
        registry.updateService(new ServiceKey("", d0.a(GetDiagnosticEventRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i144) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i145 = 29;
        registry.updateService(new ServiceKey("", d0.a(GetOperativeEventApi.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.i
            @Override // kg.a
            public final Object invoke() {
                switch (i145) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$130(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$131(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$132(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$133(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$134(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$135(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$136(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$137(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$138(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$139(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$140(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$141(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$142(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$101(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$143(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$144(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$145(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$146(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$147(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$148(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$149(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$150(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$151(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$102(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$152(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$153(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$154(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$156(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$158(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$159(registry);
                }
            }
        }));
        final int i146 = 0;
        registry.updateService(new ServiceKey("", d0.a(GetOperativeEventRequest.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i146) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(HandleGatewayEventResponse.class)), j5.z(new e(26)));
        final int i147 = 2;
        registry.updateService(new ServiceKey("", d0.a(OperativeEventObserver.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i147) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i148 = 3;
        registry.updateService(new ServiceKey("", d0.a(TransactionEventObserver.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i148) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i149 = 4;
        registry.updateService(new ServiceKey("", d0.a(AdRevenueObserver.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i149) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i150 = 5;
        registry.updateService(new ServiceKey("", d0.a(LifecycleEventObserver.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i150) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i151 = 6;
        registry.updateService(new ServiceKey("", d0.a(AppLovinCommunicatorBridge.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i151) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i152 = 7;
        registry.updateService(new ServiceKey("", d0.a(MaxAdRevenueCommunicatorProxyFactory.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i152) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i153 = 8;
        registry.updateService(new ServiceKey("", d0.a(MaxAdRevenueListener.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i153) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i154 = 9;
        registry.updateService(new ServiceKey("", d0.a(MaxAdRevenueObserver.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i154) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(UniversalRequestTtlValidator.class)), j5.z(new e(27)));
        final int i155 = 12;
        registry.updateService(new ServiceKey("universal", d0.a(UniversalRequestEventSender.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i155) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i156 = 13;
        registry.updateService(new ServiceKey(DIAGNOSTICS_EVENT_SENDER, d0.a(UniversalRequestEventSender.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i156) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i157 = 14;
        registry.updateService(new ServiceKey(OPERATIVE_EVENT_SENDER, d0.a(UniversalRequestEventSender.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i157) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i158 = 15;
        registry.updateService(new ServiceKey("", d0.a(OmFinishSession.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i158) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i159 = 16;
        registry.updateService(new ServiceKey("", d0.a(OmImpressionOccurred.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i159) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i160 = 17;
        registry.updateService(new ServiceKey("", d0.a(AndroidOmInteraction.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i160) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i161 = 18;
        registry.updateService(new ServiceKey("", d0.a(GetOmData.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i161) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i162 = 19;
        registry.updateService(new ServiceKey("", d0.a(IsOMActivated.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i162) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i163 = 20;
        registry.updateService(new ServiceKey("", d0.a(InitializeOMSDK.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i163) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i164 = 22;
        registry.updateService(new ServiceKey("", d0.a(InitializeAdQuality.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i164) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i165 = 23;
        registry.updateService(new ServiceKey("", d0.a(CoherenceLibraryManager.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i165) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey(DEV_CONSENT_PRIVACY_RULES, d0.a(FlattenerRulesUseCase.class)), j5.z(new e(28)));
        registry.updateService(new ServiceKey(LEGACY_PRIVACY_RULES, d0.a(FlattenerRulesUseCase.class)), j5.z(new e(29)));
        final int i166 = 24;
        registry.updateService(new ServiceKey("", d0.a(BackgroundWorker.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i166) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i167 = 25;
        registry.updateService(new ServiceKey("", d0.a(DiagnosticEventRequestWorkModifier.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i167) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i168 = 26;
        registry.updateService(new ServiceKey("", d0.a(GatewayClient.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i168) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        final int i169 = 27;
        registry.updateService(new ServiceKey(NAMED_SDK, d0.a(a0.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.j
            @Override // kg.a
            public final Object invoke() {
                switch (i169) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$160(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$103(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$162(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$163(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$164(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$165(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$166(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$167(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$168(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$169(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$104(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$16(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$171(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$172(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$173(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$174(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$175(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$176(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$177(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$178(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$179(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$105(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$180(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$181(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$184(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$185(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$186(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$187(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$106(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(VolumeChange.class)), j5.z(new k(0)));
        final int i170 = 0;
        registry.updateService(new ServiceKey("", d0.a(StoreMonitor.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i170) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(StoreExceptionHandler.class)), j5.z(new w0(26)));
        final int i171 = 1;
        registry.updateService(new ServiceKey("", d0.a(AndroidAttribution.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i171) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i172 = 2;
        registry.updateService(new ServiceKey("", d0.a(AdPlayerScope.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i172) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i173 = 3;
        registry.updateService(new ServiceKey("", d0.a(AndroidGetWebViewContainerUseCase.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i173) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i174 = 4;
        registry.updateService(new ServiceKey("", d0.a(Load.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i174) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i175 = 5;
        registry.updateService(new ServiceKey("", d0.a(AwaitInitialization.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i175) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i176 = 6;
        registry.updateService(new ServiceKey("", d0.a(GetAsyncHeaderBiddingToken.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i176) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i177 = 7;
        registry.updateService(new ServiceKey("", d0.a(DisplayRecovererFactory.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i177) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i178 = 9;
        registry.updateService(new ServiceKey("", d0.a(GetAdPlayer.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i178) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i179 = 10;
        registry.updateService(new ServiceKey("", d0.a(CacheWebViewAssets.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i179) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i180 = 11;
        registry.updateService(new ServiceKey("", d0.a(HandleGatewayAdResponse.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i180) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(HandleInvocationsFromAdViewer.class)), ServiceFactoryKt.factoryOf(new w0(27)));
        final int i181 = 12;
        registry.updateService(new ServiceKey("", d0.a(LegacyLoadUseCase.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i181) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i182 = 13;
        registry.updateService(new ServiceKey("", d0.a(WebViewLessLoadStrategy.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i182) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i183 = 14;
        registry.updateService(new ServiceKey("", d0.a(WebViewPool.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i183) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i184 = 15;
        registry.updateService(new ServiceKey("", d0.a(PooledWebViewContainerFactory.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i184) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i185 = 17;
        registry.updateService(new ServiceKey("", d0.a(PreShowWebViewStrategy.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i185) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i186 = 18;
        registry.updateService(new ServiceKey("", d0.a(SafeCallbackInvoke.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i186) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i187 = 19;
        registry.updateService(new ServiceKey("", d0.a(CoroutineTimer.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i187) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i188 = 20;
        registry.updateService(new ServiceKey("", d0.a(SetGameId.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i188) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i189 = 21;
        registry.updateService(new ServiceKey("", d0.a(GetGameId.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i189) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i190 = 22;
        registry.updateService(new ServiceKey("", d0.a(ValidateGameId.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i190) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i191 = 23;
        registry.updateService(new ServiceKey("", d0.a(ValidateExtrasSize.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i191) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i192 = 24;
        registry.updateService(new ServiceKey("", d0.a(ShouldUseLazyStaticDeviceInfo.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i192) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i193 = 25;
        registry.updateService(new ServiceKey("", d0.a(ShouldUseFastInit.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i193) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i194 = 27;
        registry.updateService(new ServiceKey("", d0.a(ShouldAllowInitialization.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i194) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i195 = 28;
        registry.updateService(new ServiceKey("", d0.a(CheckForGameIdAndTestModeChanges.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i195) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i196 = 29;
        registry.updateService(new ServiceKey("", d0.a(DownloadPriorityQueue.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.a
            @Override // kg.a
            public final Object invoke() {
                switch (i196) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$189(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$191(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$192(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$193(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$194(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$195(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$196(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$197(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$107(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$198(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$199(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$200(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$202(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$203(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$204(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$206(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$108(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$207(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$208(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$209(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$210(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$211(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$212(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$213(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$214(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$215(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$109(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$216(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$217(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$218(registry);
                }
            }
        }));
        final int i197 = 0;
        registry.updateService(new ServiceKey("", d0.a(CleanupDirectory.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i197) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i198 = 1;
        registry.updateService(new ServiceKey("", d0.a(FocusRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i198) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i199 = 2;
        registry.updateService(new ServiceKey("", d0.a(AndroidGetIsAdActivity.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i199) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i200 = 3;
        registry.updateService(new ServiceKey("", d0.a(AndroidGetLifecycleFlow.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i200) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i201 = 4;
        registry.updateService(new ServiceKey("", d0.a(AndroidHandleFocusCounters.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i201) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i202 = 5;
        registry.updateService(new ServiceKey("", d0.a(OfferwallAdapterBridge.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i202) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i203 = 7;
        registry.updateService(new ServiceKey("", d0.a(OfferwallManager.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i203) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i204 = 8;
        registry.updateService(new ServiceKey("", d0.a(LoadOfferwallAd.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i204) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i205 = 9;
        registry.updateService(new ServiceKey("", d0.a(GetIsOfferwallAdReady.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i205) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i206 = 10;
        registry.updateService(new ServiceKey("", d0.a(FIdDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i206) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(FIdExistenceDataSource.class)), j5.z(new w0(28)));
        final int i207 = 11;
        registry.updateService(new ServiceKey("", d0.a(AdQualityVersionDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i207) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i208 = 12;
        registry.updateService(new ServiceKey("", d0.a(CleanUpWhenOpportunityExpires.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i208) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i209 = 13;
        registry.updateService(new ServiceKey("", d0.a(OrientationRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i209) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i210 = 14;
        registry.updateService(new ServiceKey("", d0.a(AccelerometerRepository.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i210) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i211 = 15;
        registry.updateService(new ServiceKey("", d0.a(AndroidAppSetIdDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i211) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(AndroidUnityInfoDataSource.class)), j5.z(new w0(29)));
        final int i212 = 16;
        registry.updateService(new ServiceKey("", d0.a(InstallReferrerDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i212) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i213 = 17;
        registry.updateService(new ServiceKey("", d0.a(GoogleAppIdDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i213) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        final int i214 = 18;
        registry.updateService(new ServiceKey("", d0.a(ModuleInitParamsDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i214) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(HandleDebugSettings.class)), j5.z(new e(0)));
        final int i215 = 19;
        registry.updateService(new ServiceKey("", d0.a(Logger.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i215) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(IsBillingClientAvailable.class)), j5.z(new e(1)));
        final int i216 = 20;
        registry.updateService(new ServiceKey("", d0.a(UnityBootConfigDataSource.class)), j5.z(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i216) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        registry.updateService(new ServiceKey("", d0.a(GetSafeguardedInitializationPolicy.class)), j5.z(new e(2)));
        final int i217 = 22;
        registry.updateService(new ServiceKey("", d0.a(RequestUrlFactory.class)), ServiceFactoryKt.factoryOf(new kg.a() { // from class: com.unity3d.services.core.di.d
            @Override // kg.a
            public final Object invoke() {
                switch (i217) {
                    case 0:
                        return ServiceProvider.initialize$lambda$246$lambda$219(registry);
                    case 1:
                        return ServiceProvider.initialize$lambda$246$lambda$220(registry);
                    case 2:
                        return ServiceProvider.initialize$lambda$246$lambda$221(registry);
                    case 3:
                        return ServiceProvider.initialize$lambda$246$lambda$222(registry);
                    case 4:
                        return ServiceProvider.initialize$lambda$246$lambda$223(registry);
                    case 5:
                        return ServiceProvider.initialize$lambda$246$lambda$224(registry);
                    case 6:
                        return ServiceProvider.initialize$lambda$246$lambda$110(registry);
                    case 7:
                        return ServiceProvider.initialize$lambda$246$lambda$225(registry);
                    case 8:
                        return ServiceProvider.initialize$lambda$246$lambda$226(registry);
                    case 9:
                        return ServiceProvider.initialize$lambda$246$lambda$227(registry);
                    case 10:
                        return ServiceProvider.initialize$lambda$246$lambda$228(registry);
                    case 11:
                        return ServiceProvider.initialize$lambda$246$lambda$230(registry);
                    case 12:
                        return ServiceProvider.initialize$lambda$246$lambda$231(registry);
                    case 13:
                        return ServiceProvider.initialize$lambda$246$lambda$232(registry);
                    case 14:
                        return ServiceProvider.initialize$lambda$246$lambda$233(registry);
                    case 15:
                        return ServiceProvider.initialize$lambda$246$lambda$234(registry);
                    case 16:
                        return ServiceProvider.initialize$lambda$246$lambda$237(registry);
                    case 17:
                        return ServiceProvider.initialize$lambda$246$lambda$238(registry);
                    case 18:
                        return ServiceProvider.initialize$lambda$246$lambda$239(registry);
                    case 19:
                        return ServiceProvider.initialize$lambda$246$lambda$241(registry);
                    case 20:
                        return ServiceProvider.initialize$lambda$246$lambda$243(registry);
                    case 21:
                        return ServiceProvider.initialize$lambda$246$lambda$111(registry);
                    case 22:
                        return ServiceProvider.initialize$lambda$246$lambda$245(registry);
                    case 23:
                        return ServiceProvider.initialize$lambda$246$lambda$25(registry);
                    case 24:
                        return ServiceProvider.initialize$lambda$246$lambda$112(registry);
                    case 25:
                        return ServiceProvider.initialize$lambda$246$lambda$35(registry);
                    case 26:
                        return ServiceProvider.initialize$lambda$246$lambda$36(registry);
                    case 27:
                        return ServiceProvider.initialize$lambda$246$lambda$37(registry);
                    case 28:
                        return ServiceProvider.initialize$lambda$246$lambda$38(registry);
                    default:
                        return ServiceProvider.initialize$lambda$246$lambda$113(registry);
                }
            }
        }));
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 initialize$lambda$246$lambda$10(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.lifecycleCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", d0.a(ISDKDispatchers.class))), (a0) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, d0.a(a0.class))), (i1) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, d0.a(i1.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CacheAssets initialize$lambda$246$lambda$100(ServicesRegistry servicesRegistry) {
        return new AndroidCacheAssets((c0) servicesRegistry.resolveService(new ServiceKey(NAMED_LOAD_SCOPE, d0.a(c0.class))), (CacheFile) servicesRegistry.resolveService(new ServiceKey("", d0.a(CacheFile.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdRefresh initialize$lambda$246$lambda$101(ServicesRegistry servicesRegistry) {
        return new AndroidAdRefresh((AdRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRepository.class))), (CacheAssets) servicesRegistry.resolveService(new ServiceKey("", d0.a(CacheAssets.class))), (Refresh) servicesRegistry.resolveService(new ServiceKey("", d0.a(Refresh.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SendDiagnosticEvent initialize$lambda$246$lambda$102(ServicesRegistry servicesRegistry) {
        return new AndroidSendDiagnosticEvent((DiagnosticEventRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DiagnosticEventRepository.class))), (GetDiagnosticEventRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetDiagnosticEventRequest.class))), (LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(LifecycleDataSource.class))), (MediationRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SendWebViewClientErrorDiagnostics initialize$lambda$246$lambda$103(ServicesRegistry servicesRegistry) {
        return new AndroidSendWebViewClientErrorDiagnostics((SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Show initialize$lambda$246$lambda$104(ServicesRegistry servicesRegistry) {
        return new AndroidShow((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRepository.class))), (GameServerIdReader) servicesRegistry.resolveService(new ServiceKey("", d0.a(GameServerIdReader.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (ValidateExtrasSize) servicesRegistry.resolveService(new ServiceKey("", d0.a(ValidateExtrasSize.class))), (HandleGatewayAdResponse) servicesRegistry.resolveService(new ServiceKey("", d0.a(HandleGatewayAdResponse.class))), (PreShowWebViewStrategy) servicesRegistry.resolveService(new ServiceKey("", d0.a(PreShowWebViewStrategy.class))), (AccelerometerRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AccelerometerRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CacheFile initialize$lambda$246$lambda$105(ServicesRegistry servicesRegistry) {
        return new CommonCacheFile((CacheRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(CacheRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CleanAssets initialize$lambda$246$lambda$106(ServicesRegistry servicesRegistry) {
        return new CommonCleanAssets((CacheRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(CacheRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAdObject initialize$lambda$246$lambda$107(ServicesRegistry servicesRegistry) {
        return new CommonGetAdObject((AdRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetHeaderBiddingToken initialize$lambda$246$lambda$108(ServicesRegistry servicesRegistry) {
        return new CommonGetHeaderBiddingToken((BuildHeaderBiddingToken) servicesRegistry.resolveService(new ServiceKey("", d0.a(BuildHeaderBiddingToken.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BuildHeaderBiddingToken initialize$lambda$246$lambda$109(ServicesRegistry servicesRegistry) {
        return new AndroidBuildHeaderBiddingToken((GetByteStringId) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetByteStringId.class))), (GetClientInfo) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetClientInfo.class))), (GetSharedDataTimestamps) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetSharedDataTimestamps.class))), (GetLimitedSessionToken) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetLimitedSessionToken.class))), (GetInitializationData) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetInitializationData.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetInitializationState.class))), (AwaitInitialization) servicesRegistry.resolveService(new ServiceKey("", d0.a(AwaitInitialization.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(CampaignRepository.class))), (TcfRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(TcfRepository.class))), (AndroidTestDataInfo) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidTestDataInfo.class))), (OfferwallManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(OfferwallManager.class))), (MediationInfoConverter) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationInfoConverter.class))), (MediationTraitsMetadataReader) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationTraitsMetadataReader.class))), (WarmNonInitSignals) servicesRegistry.resolveService(new ServiceKey("", d0.a(WarmNonInitSignals.class))), (ShouldUseFastInit) servicesRegistry.resolveService(new ServiceKey("", d0.a(ShouldUseFastInit.class))), (c0) servicesRegistry.resolveService(new ServiceKey(NAMED_DEVICE_INFO_SCOPE, d0.a(c0.class))), (CoherenceLibraryManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(CoherenceLibraryManager.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 initialize$lambda$246$lambda$11(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.getTokenCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", d0.a(ISDKDispatchers.class))), (a0) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, d0.a(a0.class))), (i1) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, d0.a(i1.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TokenNumberProvider initialize$lambda$246$lambda$110(ServicesRegistry servicesRegistry) {
        return new CommonTokenNumberProvider((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetInitializationData initialize$lambda$246$lambda$111(ServicesRegistry servicesRegistry) {
        return new AndroidGetInitializationData((GetInitializationRequestPayload) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetInitializationRequestPayload.class))), (GetUniversalRequestSharedData) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestSharedData.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediationInitBlobMetadataReader initialize$lambda$246$lambda$112(ServicesRegistry servicesRegistry) {
        return new MediationInitBlobMetadataReader((JsonStorage) servicesRegistry.resolveService(new ServiceKey("MEMORY", d0.a(JsonStorage.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetInitializationRequestPayload initialize$lambda$246$lambda$113(ServicesRegistry servicesRegistry) {
        return new AndroidGetInitializationRequestPayload((GetClientInfo) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetClientInfo.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (LegacyUserConsentRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(LegacyUserConsentRepository.class))), (MediationInitBlobMetadataReader) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationInitBlobMetadataReader.class))), (InstallReferrerDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(InstallReferrerDataSource.class))), (GoogleAppIdDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(GoogleAppIdDataSource.class))), (ModuleInitParamsDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(ModuleInitParamsDataSource.class))), (MediationTraitsMetadataReader) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationTraitsMetadataReader.class))), (GatherQuickCapabilities) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatherQuickCapabilities.class))), (TcfRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(TcfRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetInitializationState initialize$lambda$246$lambda$114(ServicesRegistry servicesRegistry) {
        return new CommonGetInitializationState((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (SDKPropertiesManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(SDKPropertiesManager.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetIsFileCache initialize$lambda$246$lambda$115(ServicesRegistry servicesRegistry) {
        return new CommonGetIsFileCache((CacheRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(CacheRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (GetAssetFileName) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetAssetFileName.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SetInitializationState initialize$lambda$246$lambda$116(ServicesRegistry servicesRegistry) {
        return new CommonSetInitializationState((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (SDKPropertiesManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(SDKPropertiesManager.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetRequestPolicy initialize$lambda$246$lambda$117(ServicesRegistry servicesRegistry) {
        return new AndroidGetAdRequestPolicy((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAdDataRefreshRequest initialize$lambda$246$lambda$118(ServicesRegistry servicesRegistry) {
        return new AndroidGetAdDataRefreshRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(CampaignRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAdViewerRequest initialize$lambda$246$lambda$119(ServicesRegistry servicesRegistry) {
        return new AndroidGetAdViewerRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(CampaignRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 initialize$lambda$246$lambda$12(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.offerwallSignalsCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", d0.a(ISDKDispatchers.class))), (a0) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, d0.a(a0.class))), (i1) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, d0.a(i1.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAdPlayerConfigRequest initialize$lambda$246$lambda$120(ServicesRegistry servicesRegistry) {
        return new AndroidGetAdPlayerConfigRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class))), (MediationInfoConverter) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationInfoConverter.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidGetAdPlayerContext initialize$lambda$246$lambda$121(ServicesRegistry servicesRegistry) {
        return new AndroidGetAdPlayerContext((DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAdRequest initialize$lambda$246$lambda$122(ServicesRegistry servicesRegistry) {
        return new AndroidGetAdRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(CampaignRepository.class))), (WebviewConfigurationDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(WebviewConfigurationDataSource.class))), (TcfRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(TcfRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetClientInfo initialize$lambda$246$lambda$123(ServicesRegistry servicesRegistry) {
        return new AndroidGetClientInfo((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (MediationRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationRepository.class))), (OmidManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(OmidManager.class))), (OfferwallManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(OfferwallManager.class))), (FIdExistenceDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(FIdExistenceDataSource.class))), (AdQualityVersionDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdQualityVersionDataSource.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetInitializationCompletedRequest initialize$lambda$246$lambda$124(ServicesRegistry servicesRegistry) {
        return new AndroidGetInitializationCompletedRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetInitializationRequest initialize$lambda$246$lambda$125(ServicesRegistry servicesRegistry) {
        return new AndroidGetInitializationRequest((GetInitializationRequestPayload) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetInitializationRequestPayload.class))), (GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetLimitedSessionToken initialize$lambda$246$lambda$126(ServicesRegistry servicesRegistry) {
        return new AndroidGetLimitedSessionToken((DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (MediationRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetOpenGLRendererInfo initialize$lambda$246$lambda$127(ServicesRegistry servicesRegistry) {
        return new AndroidGetOpenGLRendererInfo((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetSharedDataTimestamps initialize$lambda$246$lambda$128(ServicesRegistry servicesRegistry) {
        return new AndroidGetSharedDataTimestamps((ForegroundDurationReader) servicesRegistry.resolveService(new ServiceKey("", d0.a(ForegroundDurationReader.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetUniversalRequestCommonAttributes initialize$lambda$246$lambda$129(ServicesRegistry servicesRegistry) {
        return new AndroidGetUniversalRequestCommonAttributes((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (CoherenceLibraryManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(CoherenceLibraryManager.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 initialize$lambda$246$lambda$13(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.coherenceCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", d0.a(ISDKDispatchers.class))), (a0) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, d0.a(a0.class))), (i1) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, d0.a(i1.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetUniversalRequestForPayLoad initialize$lambda$246$lambda$130(ServicesRegistry servicesRegistry) {
        return new AndroidGetUniversalRequestForPayLoad((GetUniversalRequestSharedData) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestSharedData.class))), (GetUniversalRequestCommonAttributes) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestCommonAttributes.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetUniversalRequestSharedData initialize$lambda$246$lambda$131(ServicesRegistry servicesRegistry) {
        return new AndroidGetUniversalRequestSharedData((GetSharedDataTimestamps) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetSharedDataTimestamps.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (GetLimitedSessionToken) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetLimitedSessionToken.class))), (DeveloperConsentRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeveloperConsentRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetCachedAsset initialize$lambda$246$lambda$132(ServicesRegistry servicesRegistry) {
        return new GetCachedAsset((CacheRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(CacheRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (CacheWebViewAssets) servicesRegistry.resolveService(new ServiceKey("", d0.a(CacheWebViewAssets.class))), (GetAssetFileName) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetAssetFileName.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetWebViewBridgeUseCase initialize$lambda$246$lambda$133(ServicesRegistry servicesRegistry) {
        return new CommonGetWebViewBridgeUseCase((y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetRequestPolicy initialize$lambda$246$lambda$134(ServicesRegistry servicesRegistry) {
        return new GetInitRequestPolicy((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetLatestWebViewConfiguration initialize$lambda$246$lambda$135(ServicesRegistry servicesRegistry) {
        return new GetLatestWebViewConfiguration((WebviewConfigurationDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(WebviewConfigurationDataSource.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetRequestPolicy initialize$lambda$246$lambda$136(ServicesRegistry servicesRegistry) {
        return new GetOperativeEventRequestPolicy((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetRequestPolicy initialize$lambda$246$lambda$137(ServicesRegistry servicesRegistry) {
        return new GetOtherRequestPolicy((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetPrivacyUpdateRequest initialize$lambda$246$lambda$138(ServicesRegistry servicesRegistry) {
        return new GetPrivacyUpdateRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetInitModuleListeners initialize$lambda$246$lambda$139(ServicesRegistry servicesRegistry) {
        return new AndroidGetInitModuleListeners((SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 initialize$lambda$246$lambda$14(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.omidCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", d0.a(ISDKDispatchers.class))), (a0) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, d0.a(a0.class))), (i1) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, d0.a(i1.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetIsModulesInitEnabled initialize$lambda$246$lambda$140(ServicesRegistry servicesRegistry) {
        return new AndroidGetIsModulesInitEnabled((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeliverModuleConfigs initialize$lambda$246$lambda$141(ServicesRegistry servicesRegistry) {
        return new AndroidDeliverModuleConfigs((GetInitModuleListeners) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetInitModuleListeners.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (c0) servicesRegistry.resolveService(new ServiceKey(NAMED_INIT_SCOPE, d0.a(c0.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))), (GetIsModulesInitEnabled) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetIsModulesInitEnabled.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HandleGatewayInitializationResponse initialize$lambda$246$lambda$142(ServicesRegistry servicesRegistry) {
        return new AndroidHandleGatewayInitializationResponse((TransactionEventManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(TransactionEventManager.class))), (AdRevenueObserver) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRevenueObserver.class))), (MaxAdRevenueObserver) servicesRegistry.resolveService(new ServiceKey("", d0.a(MaxAdRevenueObserver.class))), (LifecycleEventObserver) servicesRegistry.resolveService(new ServiceKey("", d0.a(LifecycleEventObserver.class))), (TriggerInitializationCompletedRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(TriggerInitializationCompletedRequest.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (c0) servicesRegistry.resolveService(new ServiceKey(NAMED_INIT_SCOPE, d0.a(c0.class))), (HandleDebugSettings) servicesRegistry.resolveService(new ServiceKey("", d0.a(HandleDebugSettings.class))), (GetSafeguardedInitializationPolicy) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetSafeguardedInitializationPolicy.class))), (NativeConfigurationOuterClass.NativeConfiguration) servicesRegistry.resolveService(new ServiceKey("", d0.a(NativeConfigurationOuterClass.NativeConfiguration.class))), (InitializeAdQuality) servicesRegistry.resolveService(new ServiceKey("", d0.a(InitializeAdQuality.class))), (DeliverModuleConfigs) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeliverModuleConfigs.class))), (CoherenceLibraryManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(CoherenceLibraryManager.class))), (c0) servicesRegistry.resolveService(new ServiceKey(NAMED_COHERENCE_SCOPE, d0.a(c0.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateAdQualitySessionToken initialize$lambda$246$lambda$143(ServicesRegistry servicesRegistry) {
        return new AndroidUpdateAdQualitySessionToken((Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))), (AdQualityVersionDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdQualityVersionDataSource.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HandleGatewayUniversalResponse initialize$lambda$246$lambda$144(ServicesRegistry servicesRegistry) {
        return new AndroidHandleGatewayUniversalResponse((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (AndroidAppSetIdDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidAppSetIdDataSource.class))), (UpdateAdQualitySessionToken) servicesRegistry.resolveService(new ServiceKey("", d0.a(UpdateAdQualitySessionToken.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewProbe initialize$lambda$246$lambda$145(ServicesRegistry servicesRegistry) {
        return new AndroidWebViewProbe((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (c0) servicesRegistry.resolveService(new ServiceKey(NAMED_INIT_SCOPE, d0.a(c0.class))), (y) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, d0.a(y.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InitializeBoldSDK initialize$lambda$246$lambda$146(ServicesRegistry servicesRegistry) {
        return new AndroidInitializeBoldSDK((y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (InitializeOMSDK) servicesRegistry.resolveService(new ServiceKey("", d0.a(InitializeOMSDK.class))), (GetInitializationRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetInitializationRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_INIT_REQ, d0.a(GetRequestPolicy.class))), (CleanAssets) servicesRegistry.resolveService(new ServiceKey("", d0.a(CleanAssets.class))), (HandleGatewayInitializationResponse) servicesRegistry.resolveService(new ServiceKey("", d0.a(HandleGatewayInitializationResponse.class))), (DeliverModuleConfigs) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeliverModuleConfigs.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayClient.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (EventObservers) servicesRegistry.resolveService(new ServiceKey("", d0.a(EventObservers.class))), (TriggerInitializeListener) servicesRegistry.resolveService(new ServiceKey("", d0.a(TriggerInitializeListener.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (DiagnosticEventRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DiagnosticEventRepository.class))), (StorageManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(StorageManager.class))), (SDKPropertiesManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(SDKPropertiesManager.class))), (GetGameId) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetGameId.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))), (AndroidHandleFocusCounters) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidHandleFocusCounters.class))), (OptimisticInitializationManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(OptimisticInitializationManager.class))), (GetIsModulesInitEnabled) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetIsModulesInitEnabled.class))), (WebViewProbe) servicesRegistry.resolveService(new ServiceKey("", d0.a(WebViewProbe.class))), (StaticDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(StaticDeviceInfoDataSource.class))), (c0) servicesRegistry.resolveService(new ServiceKey(NAMED_DEVICE_INFO_SCOPE, d0.a(c0.class))), (WarmNonInitSignals) servicesRegistry.resolveService(new ServiceKey("", d0.a(WarmNonInitSignals.class))), (ShouldUseFastInit) servicesRegistry.resolveService(new ServiceKey("", d0.a(ShouldUseFastInit.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LegacyShowUseCase initialize$lambda$246$lambda$147(ServicesRegistry servicesRegistry) {
        return new LegacyShowUseCase((Show) servicesRegistry.resolveService(new ServiceKey("", d0.a(Show.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (GetOperativeEventApi) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetOperativeEventApi.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetInitializationState.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (SafeCallbackInvoke) servicesRegistry.resolveService(new ServiceKey("", d0.a(SafeCallbackInvoke.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SendPrivacyUpdateRequest initialize$lambda$246$lambda$148(ServicesRegistry servicesRegistry) {
        return new SendPrivacyUpdateRequest((GetPrivacyUpdateRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetPrivacyUpdateRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_OTHER_REQ, d0.a(GetRequestPolicy.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayClient.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TriggerInitializationCompletedRequest initialize$lambda$246$lambda$149(ServicesRegistry servicesRegistry) {
        return new AndroidTriggerInitializationCompletedRequest((GetInitializationCompletedRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetInitializationCompletedRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_INIT_REQ, d0.a(GetRequestPolicy.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayClient.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i1 initialize$lambda$246$lambda$15(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.publicApiJob((DiagnosticEventRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DiagnosticEventRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TriggerInitializeListener initialize$lambda$246$lambda$150(ServicesRegistry servicesRegistry) {
        return new TriggerInitializeListener((y) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, d0.a(y.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DiagnosticEventObserver initialize$lambda$246$lambda$151(ServicesRegistry servicesRegistry) {
        return new DiagnosticEventObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class))), (GetDiagnosticEventBatchRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetDiagnosticEventBatchRequest.class))), (y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (DiagnosticEventRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DiagnosticEventRepository.class))), (UniversalRequestDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(UniversalRequestDataSource.class))), (BackgroundWorker) servicesRegistry.resolveService(new ServiceKey("", d0.a(BackgroundWorker.class))), (UniversalRequestEventSender) servicesRegistry.resolveService(new ServiceKey(DIAGNOSTICS_EVENT_SENDER, d0.a(UniversalRequestEventSender.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_OTHER_REQ, d0.a(GetRequestPolicy.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventObservers initialize$lambda$246$lambda$152(ServicesRegistry servicesRegistry) {
        return new EventObservers((OperativeEventObserver) servicesRegistry.resolveService(new ServiceKey("", d0.a(OperativeEventObserver.class))), (DiagnosticEventObserver) servicesRegistry.resolveService(new ServiceKey("", d0.a(DiagnosticEventObserver.class))), (TransactionEventObserver) servicesRegistry.resolveService(new ServiceKey("", d0.a(TransactionEventObserver.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetTransactionData initialize$lambda$246$lambda$153(ServicesRegistry servicesRegistry) {
        return new AndroidGetTransactionData((GetByteStringId) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetByteStringId.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetTransactionRequest initialize$lambda$246$lambda$154(ServicesRegistry servicesRegistry) {
        return new CommonGetTransactionRequest((DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAdRevenueEventData initialize$lambda$246$lambda$155() {
        return new AndroidGetAdRevenueEventData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HandleAdRevenueEvent initialize$lambda$246$lambda$156(ServicesRegistry servicesRegistry) {
        return new HandleAdRevenueEvent((AdRevenueRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRevenueRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (GetAdRevenueEventData) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetAdRevenueEventData.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetDiagnosticEventBatchRequest initialize$lambda$246$lambda$157() {
        return new GetDiagnosticEventBatchRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetDiagnosticEventRequest initialize$lambda$246$lambda$158(ServicesRegistry servicesRegistry) {
        return new GetDiagnosticEventRequest((GetSharedDataTimestamps) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetSharedDataTimestamps.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetOperativeEventApi initialize$lambda$246$lambda$159(ServicesRegistry servicesRegistry) {
        return new GetOperativeEventApi((OperativeEventRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(OperativeEventRepository.class))), (GetOperativeEventRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetOperativeEventRequest.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteStringDataSource initialize$lambda$246$lambda$16(ServicesRegistry servicesRegistry) {
        return new AndroidLegacyConfigStoreDataSource((StorageManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(StorageManager.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetOperativeEventRequest initialize$lambda$246$lambda$160(ServicesRegistry servicesRegistry) {
        return new GetOperativeEventRequest((GetByteStringId) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetByteStringId.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(CampaignRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HandleGatewayEventResponse initialize$lambda$246$lambda$161() {
        return new AndroidHandleGatewayEventResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OperativeEventObserver initialize$lambda$246$lambda$162(ServicesRegistry servicesRegistry) {
        return new OperativeEventObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class))), (y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (OperativeEventRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(OperativeEventRepository.class))), (UniversalRequestDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(UniversalRequestDataSource.class))), (BackgroundWorker) servicesRegistry.resolveService(new ServiceKey("", d0.a(BackgroundWorker.class))), (UniversalRequestEventSender) servicesRegistry.resolveService(new ServiceKey(OPERATIVE_EVENT_SENDER, d0.a(UniversalRequestEventSender.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_OPERATIVE_REQ, d0.a(GetRequestPolicy.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TransactionEventObserver initialize$lambda$246$lambda$163(ServicesRegistry servicesRegistry) {
        return new TransactionEventObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class))), (c0) servicesRegistry.resolveService(new ServiceKey(NAMED_TRANSACTION_SCOPE, d0.a(c0.class))), (TransactionEventRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(TransactionEventRepository.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayClient.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_OTHER_REQ, d0.a(GetRequestPolicy.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_IAP_TRANSACTION, d0.a(ByteStringDataSource.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdRevenueObserver initialize$lambda$246$lambda$164(ServicesRegistry servicesRegistry) {
        return new AdRevenueObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class))), (c0) servicesRegistry.resolveService(new ServiceKey(NAMED_ILRD_SCOPE, d0.a(c0.class))), (AdRevenueRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRevenueRepository.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayClient.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_OTHER_REQ, d0.a(GetRequestPolicy.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecycleEventObserver initialize$lambda$246$lambda$165(ServicesRegistry servicesRegistry) {
        return new LifecycleEventObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetUniversalRequestForPayLoad.class))), (c0) servicesRegistry.resolveService(new ServiceKey(NAMED_LIFECYCLE_SCOPE, d0.a(c0.class))), (LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(LifecycleDataSource.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayClient.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_OTHER_REQ, d0.a(GetRequestPolicy.class))), (GetByteStringId) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetByteStringId.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppLovinCommunicatorBridge initialize$lambda$246$lambda$166(ServicesRegistry servicesRegistry) {
        return new AppLovinCommunicatorBridge((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MaxAdRevenueCommunicatorProxyFactory initialize$lambda$246$lambda$167(ServicesRegistry servicesRegistry) {
        return new MaxAdRevenueCommunicatorProxyFactory((Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MaxAdRevenueListener initialize$lambda$246$lambda$168(ServicesRegistry servicesRegistry) {
        return new MaxAdRevenueListener((HandleAdRevenueEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(HandleAdRevenueEvent.class))), (c0) servicesRegistry.resolveService(new ServiceKey(NAMED_ILRD_SCOPE, d0.a(c0.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MaxAdRevenueObserver initialize$lambda$246$lambda$169(ServicesRegistry servicesRegistry) {
        return new MaxAdRevenueObserver((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))), (AppLovinCommunicatorBridge) servicesRegistry.resolveService(new ServiceKey("", d0.a(AppLovinCommunicatorBridge.class))), (MaxAdRevenueListener) servicesRegistry.resolveService(new ServiceKey("", d0.a(MaxAdRevenueListener.class))), (MaxAdRevenueCommunicatorProxyFactory) servicesRegistry.resolveService(new ServiceKey("", d0.a(MaxAdRevenueCommunicatorProxyFactory.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w3.g initialize$lambda$246$lambda$17(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.privacyDataStore((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UniversalRequestTtlValidator initialize$lambda$246$lambda$170() {
        return new CommonUniversalRequestTtlValidator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UniversalRequestEventSender initialize$lambda$246$lambda$171(ServicesRegistry servicesRegistry) {
        return new UniversalRequestEventSender((GatewayClient) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayClient.class))), (HandleGatewayEventResponse) servicesRegistry.resolveService(new ServiceKey("", d0.a(HandleGatewayEventResponse.class))), (UniversalRequestTtlValidator) servicesRegistry.resolveService(new ServiceKey("", d0.a(UniversalRequestTtlValidator.class))), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UniversalRequestEventSender initialize$lambda$246$lambda$172(ServicesRegistry servicesRegistry) {
        return new UniversalRequestEventSender((GatewayClient) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayClient.class))), (HandleGatewayEventResponse) servicesRegistry.resolveService(new ServiceKey("", d0.a(HandleGatewayEventResponse.class))), (UniversalRequestTtlValidator) servicesRegistry.resolveService(new ServiceKey("", d0.a(UniversalRequestTtlValidator.class))), OperationType.DIAGNOSTIC_EVENT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UniversalRequestEventSender initialize$lambda$246$lambda$173(ServicesRegistry servicesRegistry) {
        return new UniversalRequestEventSender((GatewayClient) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayClient.class))), (HandleGatewayEventResponse) servicesRegistry.resolveService(new ServiceKey("", d0.a(HandleGatewayEventResponse.class))), (UniversalRequestTtlValidator) servicesRegistry.resolveService(new ServiceKey("", d0.a(UniversalRequestTtlValidator.class))), OperationType.OPERATIVE_EVENT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmFinishSession initialize$lambda$246$lambda$174(ServicesRegistry servicesRegistry) {
        return new AndroidOmFinishSession((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(OpenMeasurementRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmImpressionOccurred initialize$lambda$246$lambda$175(ServicesRegistry servicesRegistry) {
        return new AndroidOmImpressionOccurred((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(OpenMeasurementRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidOmInteraction initialize$lambda$246$lambda$176(ServicesRegistry servicesRegistry) {
        return new AndroidOmStartSession((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(OpenMeasurementRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetOmData initialize$lambda$246$lambda$177(ServicesRegistry servicesRegistry) {
        return new CommonGetOmData((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(OpenMeasurementRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IsOMActivated initialize$lambda$246$lambda$178(ServicesRegistry servicesRegistry) {
        return new CommonIsOMActivated((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(OpenMeasurementRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InitializeOMSDK initialize$lambda$246$lambda$179(ServicesRegistry servicesRegistry) {
        return new AndroidInitializeOMSDK((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(OpenMeasurementRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteStringDataSource initialize$lambda$246$lambda$18(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.privacyDataStore((w3.g) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_PRIVACY, d0.a(w3.g.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InitializeAdQuality initialize$lambda$246$lambda$180(ServicesRegistry servicesRegistry) {
        return new AndroidInitializeAdQuality((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))), (GetGameId) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetGameId.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoherenceLibraryManager initialize$lambda$246$lambda$181(ServicesRegistry servicesRegistry) {
        return new AndroidCoherenceLibraryManager((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlattenerRulesUseCase initialize$lambda$246$lambda$182() {
        return new DeveloperConsentFlattenerRulesUseCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlattenerRulesUseCase initialize$lambda$246$lambda$183() {
        return new LegacyUserConsentFlattenerRulesUseCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BackgroundWorker initialize$lambda$246$lambda$184(ServicesRegistry servicesRegistry) {
        return new BackgroundWorker((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DiagnosticEventRequestWorkModifier initialize$lambda$246$lambda$185(ServicesRegistry servicesRegistry) {
        return new DiagnosticEventRequestWorkModifier((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GatewayClient initialize$lambda$246$lambda$186(ServicesRegistry servicesRegistry) {
        return new CommonGatewayClient((HttpClientProvider) servicesRegistry.resolveService(new ServiceKey("", d0.a(HttpClientProvider.class))), (HandleGatewayUniversalResponse) servicesRegistry.resolveService(new ServiceKey("", d0.a(HandleGatewayUniversalResponse.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (RequestUrlFactory) servicesRegistry.resolveService(new ServiceKey("", d0.a(RequestUrlFactory.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a0 initialize$lambda$246$lambda$187(ServicesRegistry servicesRegistry) {
        return new SDKErrorHandler((y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VolumeChange initialize$lambda$246$lambda$188() {
        return new VolumeChangeContentObserver();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StoreMonitor initialize$lambda$246$lambda$189(ServicesRegistry servicesRegistry) {
        return new StoreMonitor((StoreExceptionHandler) servicesRegistry.resolveService(new ServiceKey("", d0.a(StoreExceptionHandler.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w3.g initialize$lambda$246$lambda$19(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.privacyFsmDataStore((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StoreExceptionHandler initialize$lambda$246$lambda$190() {
        return new GatewayStoreExceptionHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidAttribution initialize$lambda$246$lambda$191(ServicesRegistry servicesRegistry) {
        return new AndroidAttribution((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", d0.a(ISDKDispatchers.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdPlayerScope initialize$lambda$246$lambda$192(ServicesRegistry servicesRegistry) {
        return new AdPlayerScope((y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (a0) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, d0.a(a0.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidGetWebViewContainerUseCase initialize$lambda$246$lambda$193(ServicesRegistry servicesRegistry) {
        return new AndroidGetWebViewContainerUseCase((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (GetCachedAsset) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetCachedAsset.class))), (SendWebViewClientErrorDiagnostics) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendWebViewClientErrorDiagnostics.class))), (y) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, d0.a(y.class))), (y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Load initialize$lambda$246$lambda$194(ServicesRegistry servicesRegistry) {
        return new AndroidLoad((y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (GetAdRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetAdRequest.class))), (GetAdPlayerConfigRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetAdPlayerConfigRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_AD_REQ, d0.a(GetRequestPolicy.class))), (HandleGatewayAdResponse) servicesRegistry.resolveService(new ServiceKey("", d0.a(HandleGatewayAdResponse.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayClient.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (ValidateExtrasSize) servicesRegistry.resolveService(new ServiceKey("", d0.a(ValidateExtrasSize.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AwaitInitialization initialize$lambda$246$lambda$195(ServicesRegistry servicesRegistry) {
        return new CommonAwaitInitialization((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAsyncHeaderBiddingToken initialize$lambda$246$lambda$196(ServicesRegistry servicesRegistry) {
        return new CommonInitAwaitingGetHeaderBiddingToken((GetHeaderBiddingToken) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetHeaderBiddingToken.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetInitializationState.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (SafeCallbackInvoke) servicesRegistry.resolveService(new ServiceKey("", d0.a(SafeCallbackInvoke.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayRecovererFactory initialize$lambda$246$lambda$197(ServicesRegistry servicesRegistry) {
        return DisplayRecovererKt.displayRecovererFactory((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (FocusRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(FocusRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (OrientationRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(OrientationRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAdPlayer initialize$lambda$246$lambda$198(ServicesRegistry servicesRegistry) {
        return new CommonGetAdPlayer((DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(OpenMeasurementRepository.class))), (OfferwallManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(OfferwallManager.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRepository.class))), (LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(LifecycleDataSource.class))), (OrientationRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(OrientationRepository.class))), (Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (DisplayRecovererFactory) servicesRegistry.resolveService(new ServiceKey("", d0.a(DisplayRecovererFactory.class))), (CurrentActivityDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(CurrentActivityDataSource.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CacheWebViewAssets initialize$lambda$246$lambda$199(ServicesRegistry servicesRegistry) {
        return new AndroidCacheWebViewAssets((CacheRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(CacheRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteStringDataSource initialize$lambda$246$lambda$20(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.privacyFsmDataStore((w3.g) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_PRIVACY_FSM, d0.a(w3.g.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HandleGatewayAdResponse initialize$lambda$246$lambda$200(ServicesRegistry servicesRegistry) {
        return new AndroidHandleGatewayAdResponse((AdRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRepository.class))), (AndroidGetWebViewContainerUseCase) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidGetWebViewContainerUseCase.class))), (GetWebViewBridgeUseCase) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetWebViewBridgeUseCase.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeviceInfoRepository.class))), (HandleInvocationsFromAdViewer) servicesRegistry.resolveService(new ServiceKey("", d0.a(HandleInvocationsFromAdViewer.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(CampaignRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (GetOperativeEventApi) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetOperativeEventApi.class))), (GetLatestWebViewConfiguration) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetLatestWebViewConfiguration.class))), (AdPlayerScope) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdPlayerScope.class))), (GetAdPlayer) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetAdPlayer.class))), (CacheWebViewAssets) servicesRegistry.resolveService(new ServiceKey("", d0.a(CacheWebViewAssets.class))), (WebViewLessLoadStrategy) servicesRegistry.resolveService(new ServiceKey("", d0.a(WebViewLessLoadStrategy.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (PreShowWebViewStrategy) servicesRegistry.resolveService(new ServiceKey("", d0.a(PreShowWebViewStrategy.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HandleInvocationsFromAdViewer initialize$lambda$246$lambda$201() {
        return new HandleInvocationsFromAdViewer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LegacyLoadUseCase initialize$lambda$246$lambda$202(ServicesRegistry servicesRegistry) {
        return new LegacyLoadUseCase((Load) servicesRegistry.resolveService(new ServiceKey("", d0.a(Load.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetInitializationState.class))), (AwaitInitialization) servicesRegistry.resolveService(new ServiceKey("", d0.a(AwaitInitialization.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRepository.class))), (SafeCallbackInvoke) servicesRegistry.resolveService(new ServiceKey("", d0.a(SafeCallbackInvoke.class))), (CleanUpWhenOpportunityExpires) servicesRegistry.resolveService(new ServiceKey("", d0.a(CleanUpWhenOpportunityExpires.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewLessLoadStrategy initialize$lambda$246$lambda$203(ServicesRegistry servicesRegistry) {
        return new AndroidWebViewLessLoadStrategy((AdRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(CampaignRepository.class))), (CacheAssets) servicesRegistry.resolveService(new ServiceKey("", d0.a(CacheAssets.class))), (AdRefresh) servicesRegistry.resolveService(new ServiceKey("", d0.a(AdRefresh.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewPool initialize$lambda$246$lambda$204(ServicesRegistry servicesRegistry) {
        return new AndroidWebViewPool((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (y) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, d0.a(y.class))), (GetCachedAsset) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetCachedAsset.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PooledWebViewContainerFactory initialize$lambda$246$lambda$206(final ServicesRegistry servicesRegistry) {
        return new PooledWebViewContainerFactory() { // from class: com.unity3d.services.core.di.h
            @Override // com.unity3d.ads.adplayer.webviewpool.PooledWebViewContainerFactory
            public final AndroidWebViewContainer create(PoolEntry poolEntry, c0 c0Var, AdObject adObject) {
                return ServiceProvider.initialize$lambda$246$lambda$206$lambda$205(servicesRegistry, poolEntry, c0Var, adObject);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidWebViewContainer initialize$lambda$246$lambda$206$lambda$205(ServicesRegistry servicesRegistry, PoolEntry entry, c0 adPlayerScope, AdObject adObject) {
        m.f(entry, "entry");
        m.f(adPlayerScope, "adPlayerScope");
        m.f(adObject, "adObject");
        return new AndroidWebViewContainer(entry.getWebView(), entry.getClient(), (SendWebViewClientErrorDiagnostics) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendWebViewClientErrorDiagnostics.class))), (y) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, d0.a(y.class))), (y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), adPlayerScope, (Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), adObject, (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PreShowWebViewStrategy initialize$lambda$246$lambda$207(ServicesRegistry servicesRegistry) {
        NativeConfigurationOuterClass.FeatureFlags featureFlags = ((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class)))).getNativeConfiguration().getFeatureFlags();
        int webviewPoolSize = featureFlags.getWebviewPoolSize();
        if (webviewPoolSize <= 0) {
            webviewPoolSize = 2;
        }
        NativeConfigurationOuterClass.PreShowWebViewStrategy preShowWebviewStrategy = featureFlags.getPreShowWebviewStrategy();
        int i4 = preShowWebviewStrategy == null ? -1 : WhenMappings.$EnumSwitchMapping$0[preShowWebviewStrategy.ordinal()];
        if (i4 == 1) {
            return new EagerPreloadOnLoadStrategy((AndroidGetWebViewContainerUseCase) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidGetWebViewContainerUseCase.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
        }
        if (i4 != 2) {
            return i4 != 3 ? new DisabledPreShowStrategy((AndroidGetWebViewContainerUseCase) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidGetWebViewContainerUseCase.class)))) : new PoolPreloadOnLoadStrategy((WebViewPool) servicesRegistry.resolveService(new ServiceKey("", d0.a(WebViewPool.class))), webviewPoolSize, (PooledWebViewContainerFactory) servicesRegistry.resolveService(new ServiceKey("", d0.a(PooledWebViewContainerFactory.class))));
        }
        return new PoolAcquireAtShowStrategy((WebViewPool) servicesRegistry.resolveService(new ServiceKey("", d0.a(WebViewPool.class))), webviewPoolSize, (PooledWebViewContainerFactory) servicesRegistry.resolveService(new ServiceKey("", d0.a(PooledWebViewContainerFactory.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SafeCallbackInvoke initialize$lambda$246$lambda$208(ServicesRegistry servicesRegistry) {
        return new CommonSafeCallbackInvoke((y) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, d0.a(y.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineTimer initialize$lambda$246$lambda$209(ServicesRegistry servicesRegistry) {
        return new CommonCoroutineTimer((y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w3.g initialize$lambda$246$lambda$21(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.nativeConfigurationDataStore((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SetGameId initialize$lambda$246$lambda$210(ServicesRegistry servicesRegistry) {
        return new CommonSetGameId((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetGameId initialize$lambda$246$lambda$211(ServicesRegistry servicesRegistry) {
        return new CommonGetGameId((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ValidateGameId initialize$lambda$246$lambda$212(ServicesRegistry servicesRegistry) {
        return new CommonValidateGameId((GetGameId) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetGameId.class))), (SetGameId) servicesRegistry.resolveService(new ServiceKey("", d0.a(SetGameId.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ValidateExtrasSize initialize$lambda$246$lambda$213(ServicesRegistry servicesRegistry) {
        return new ValidateExtrasSize((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShouldUseLazyStaticDeviceInfo initialize$lambda$246$lambda$214(ServicesRegistry servicesRegistry) {
        return new AndroidShouldUseLazyStaticDeviceInfo((MediationTraitsMetadataReader) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationTraitsMetadataReader.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShouldUseFastInit initialize$lambda$246$lambda$215(ServicesRegistry servicesRegistry) {
        return new AndroidShouldUseFastInit((MediationTraitsMetadataReader) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationTraitsMetadataReader.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShouldAllowInitialization initialize$lambda$246$lambda$216(ServicesRegistry servicesRegistry) {
        return new CommonShouldAllowInitialization((CheckForGameIdAndTestModeChanges) servicesRegistry.resolveService(new ServiceKey("", d0.a(CheckForGameIdAndTestModeChanges.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetInitializationState.class))), (SetInitializationState) servicesRegistry.resolveService(new ServiceKey("", d0.a(SetInitializationState.class))), (ValidateGameId) servicesRegistry.resolveService(new ServiceKey("", d0.a(ValidateGameId.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CheckForGameIdAndTestModeChanges initialize$lambda$246$lambda$217(ServicesRegistry servicesRegistry) {
        return new CommonCheckForGameIdAndTestModeChanges((GetGameId) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetGameId.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadPriorityQueue initialize$lambda$246$lambda$218(ServicesRegistry servicesRegistry) {
        return new DownloadPriorityQueue((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CleanupDirectory initialize$lambda$246$lambda$219(ServicesRegistry servicesRegistry) {
        return new CleanupDirectory((Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteStringDataSource initialize$lambda$246$lambda$22(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.nativeConfigurationDataStore((w3.g) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_NATIVE_CONFIG, d0.a(w3.g.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FocusRepository initialize$lambda$246$lambda$220(ServicesRegistry servicesRegistry) {
        return new FocusRepository((AndroidGetLifecycleFlow) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidGetLifecycleFlow.class))), (y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidGetIsAdActivity initialize$lambda$246$lambda$221(ServicesRegistry servicesRegistry) {
        return new AndroidGetIsAdActivity((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidGetLifecycleFlow initialize$lambda$246$lambda$222(ServicesRegistry servicesRegistry) {
        return new AndroidGetLifecycleFlow((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidHandleFocusCounters initialize$lambda$246$lambda$223(ServicesRegistry servicesRegistry) {
        return new AndroidHandleFocusCounters((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (FocusRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(FocusRepository.class))), (AndroidGetIsAdActivity) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidGetIsAdActivity.class))), (y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final OfferwallAdapterBridge initialize$lambda$246$lambda$224(ServicesRegistry servicesRegistry) {
        return new OfferwallAdapterBridge((c0) servicesRegistry.resolveService(new ServiceKey(NAMED_OFFERWALL_SCOPE, d0.a(c0.class))), null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OfferwallManager initialize$lambda$246$lambda$225(ServicesRegistry servicesRegistry) {
        return new AndroidOfferwallManager((OfferwallAdapterBridge) servicesRegistry.resolveService(new ServiceKey("", d0.a(OfferwallAdapterBridge.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoadOfferwallAd initialize$lambda$246$lambda$226(ServicesRegistry servicesRegistry) {
        return new LoadOfferwallAd((OfferwallManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(OfferwallManager.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetIsOfferwallAdReady initialize$lambda$246$lambda$227(ServicesRegistry servicesRegistry) {
        return new GetIsOfferwallAdReady((OfferwallManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(OfferwallManager.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FIdDataSource initialize$lambda$246$lambda$228(ServicesRegistry servicesRegistry) {
        return new CachedFIdDataSource((y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))), new AndroidFIdDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FIdExistenceDataSource initialize$lambda$246$lambda$229() {
        return new AndroidFIdExistenceDataSource(Constants.FID_CLASS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w3.g initialize$lambda$246$lambda$23(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.glInfoDataStore((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))), (w3.e) servicesRegistry.resolveService(new ServiceKey(PREF_GL_INFO, d0.a(w3.e.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdQualityVersionDataSource initialize$lambda$246$lambda$230(ServicesRegistry servicesRegistry) {
        return new AndroidAdQualityVersionDataSource((Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CleanUpWhenOpportunityExpires initialize$lambda$246$lambda$231(ServicesRegistry servicesRegistry) {
        return new CleanUpWhenOpportunityExpires((y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))), (PreShowWebViewStrategy) servicesRegistry.resolveService(new ServiceKey("", d0.a(PreShowWebViewStrategy.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrientationRepository initialize$lambda$246$lambda$232(ServicesRegistry servicesRegistry) {
        return new OrientationRepository((AndroidGetLifecycleFlow) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidGetLifecycleFlow.class))), (y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccelerometerRepository initialize$lambda$246$lambda$233(ServicesRegistry servicesRegistry) {
        return new AccelerometerRepository((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidAppSetIdDataSource initialize$lambda$246$lambda$234(ServicesRegistry servicesRegistry) {
        return new AndroidAppSetIdDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidUnityInfoDataSource initialize$lambda$246$lambda$236() {
        return new AndroidUnityInfoDataSource(new e(10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstallReferrerDataSource initialize$lambda$246$lambda$237(ServicesRegistry servicesRegistry) {
        return new AndroidInstallReferrerDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (c0) servicesRegistry.resolveService(new ServiceKey(NAMED_INIT_SCOPE, d0.a(c0.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GoogleAppIdDataSource initialize$lambda$246$lambda$238(ServicesRegistry servicesRegistry) {
        return new AndroidGoogleAppIdDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModuleInitParamsDataSource initialize$lambda$246$lambda$239(ServicesRegistry servicesRegistry) {
        return new AndroidModuleInitParamsDataSource((GetInitModuleListeners) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetInitModuleListeners.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))), (GetIsModulesInitEnabled) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetIsModulesInitEnabled.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteStringDataSource initialize$lambda$246$lambda$24(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.glInfoDataStore((w3.g) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_GL_INFO, d0.a(w3.g.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HandleDebugSettings initialize$lambda$246$lambda$240() {
        return new HandleDebugSettings();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Logger initialize$lambda$246$lambda$241(ServicesRegistry servicesRegistry) {
        return new UnityLogger((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (CreateFile) servicesRegistry.resolveService(new ServiceKey("", d0.a(CreateFile.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IsBillingClientAvailable initialize$lambda$246$lambda$242() {
        return new IsBillingClientAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UnityBootConfigDataSource initialize$lambda$246$lambda$243(ServicesRegistry servicesRegistry) {
        return new AndroidUnityBootConfigDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetSafeguardedInitializationPolicy initialize$lambda$246$lambda$244() {
        return new AndroidGetSafeguardedInitializationPolicy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RequestUrlFactory initialize$lambda$246$lambda$245(ServicesRegistry servicesRegistry) {
        return new AndroidRequestUrlFactory((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UniversalRequestDataStoreProvider initialize$lambda$246$lambda$25(ServicesRegistry servicesRegistry) {
        return new UniversalRequestDataStoreProvider((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w3.g initialize$lambda$246$lambda$26(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.iapTransactionDataStore((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteStringDataSource initialize$lambda$246$lambda$27(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.iapTransactionDataStore((w3.g) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_IAP_TRANSACTION, d0.a(w3.g.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w3.g initialize$lambda$246$lambda$28(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.webViewConfigurationDataStore((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CronetEngineBuilderFactory initialize$lambda$246$lambda$33() {
        return new CronetEngineBuilderFactory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final IsCronetFallbackAvailable initialize$lambda$246$lambda$34() {
        return new IsCronetFallbackAvailable(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpClientProvider initialize$lambda$246$lambda$35(ServicesRegistry servicesRegistry) {
        return new AndroidHttpClientProvider((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", d0.a(ISDKDispatchers.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (CronetEngineBuilderFactory) servicesRegistry.resolveService(new ServiceKey("", d0.a(CronetEngineBuilderFactory.class))), (MediationTraitsMetadataReader) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationTraitsMetadataReader.class))), (IsCronetFallbackAvailable) servicesRegistry.resolveService(new ServiceKey("", d0.a(IsCronetFallbackAvailable.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpClient initialize$lambda$246$lambda$36(ServicesRegistry servicesRegistry) {
        return (HttpClient) e0.I(ag.i.f965a, new ServiceProvider$initialize$1$37$1(servicesRegistry, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediationTraitsMetadataReader initialize$lambda$246$lambda$37(ServicesRegistry servicesRegistry) {
        return new MediationTraitsMetadataReader((JsonStorage) servicesRegistry.resolveService(new ServiceKey("MEMORY", d0.a(JsonStorage.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final GatherQuickCapabilities initialize$lambda$246$lambda$38(ServicesRegistry servicesRegistry) {
        return new AndroidGatherQuickCapabilities(th.F(new WorkManagerCapabilitiesChecker((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), null, 2, 0 == true ? 1 : 0), new ClassPresenceCapabilitiesChecker(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TcfDataSource initialize$lambda$246$lambda$39() {
        return new AndroidTcfDataSource();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TcfRepository initialize$lambda$246$lambda$40(ServicesRegistry servicesRegistry) {
        return new AndroidTcfRepository((TcfDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(TcfDataSource.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidManifestIntPropertyReader initialize$lambda$246$lambda$41(ServicesRegistry servicesRegistry) {
        return new AndroidManifestIntPropertyReader((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidManifestStringPropertyReader initialize$lambda$246$lambda$42(ServicesRegistry servicesRegistry) {
        return new AndroidManifestStringPropertyReader((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidTestDataInfo initialize$lambda$246$lambda$43(ServicesRegistry servicesRegistry) {
        return new AndroidTestDataInfo((AndroidManifestIntPropertyReader) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidManifestIntPropertyReader.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GameServerIdReader initialize$lambda$246$lambda$44(ServicesRegistry servicesRegistry) {
        return new GameServerIdReader((JsonStorage) servicesRegistry.resolveService(new ServiceKey("PUBLIC", d0.a(JsonStorage.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StoreDataSource initialize$lambda$246$lambda$45(ServicesRegistry servicesRegistry) {
        return new AndroidStoreDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnalyticsDataSource initialize$lambda$246$lambda$46() {
        return new AndroidAnalyticsDataSource();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeveloperConsentDataSource initialize$lambda$246$lambda$47(ServicesRegistry servicesRegistry) {
        return new AndroidDeveloperConsentDataSource((FlattenerRulesUseCase) servicesRegistry.resolveService(new ServiceKey(DEV_CONSENT_PRIVACY_RULES, d0.a(FlattenerRulesUseCase.class))), (JsonStorage) servicesRegistry.resolveService(new ServiceKey("PUBLIC", d0.a(JsonStorage.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DynamicDeviceInfoDataSource initialize$lambda$246$lambda$48(ServicesRegistry servicesRegistry) {
        return new AndroidDynamicDeviceInfoDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(LifecycleDataSource.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))), (AccelerometerRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(AccelerometerRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LegacyUserConsentDataSource initialize$lambda$246$lambda$49(ServicesRegistry servicesRegistry) {
        return new AndroidLegacyUserConsentDataSource((FlattenerRulesUseCase) servicesRegistry.resolveService(new ServiceKey(LEGACY_PRIVACY_RULES, d0.a(FlattenerRulesUseCase.class))), (JsonStorage) servicesRegistry.resolveService(new ServiceKey("PRIVATE", d0.a(JsonStorage.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 initialize$lambda$246$lambda$5(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.initCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", d0.a(ISDKDispatchers.class))), (a0) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, d0.a(a0.class))), (i1) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, d0.a(i1.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecycleDataSource initialize$lambda$246$lambda$50() {
        return new AndroidLifecycleDataSource();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CurrentActivityDataSource initialize$lambda$246$lambda$51(ServicesRegistry servicesRegistry) {
        return new AndroidCurrentActivityDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ForegroundDurationReader initialize$lambda$246$lambda$53(ServicesRegistry servicesRegistry) {
        AppForegroundDurationObserver appForegroundDurationObserver = new AppForegroundDurationObserver((LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(LifecycleDataSource.class))), (y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), null, null, 12, null);
        appForegroundDurationObserver.invoke();
        return appForegroundDurationObserver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CacheDataSource initialize$lambda$246$lambda$54(ServicesRegistry servicesRegistry) {
        return new AndroidLocalCacheDataSource((CreateFile) servicesRegistry.resolveService(new ServiceKey("", d0.a(CreateFile.class))), (GetFileExtensionFromUrl) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetFileExtensionFromUrl.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreateFile initialize$lambda$246$lambda$55() {
        return new CommonCreateFile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetFileExtensionFromUrl initialize$lambda$246$lambda$56(ServicesRegistry servicesRegistry) {
        return new CommonGetFileExtensionFromUrl((RemoveUrlQuery) servicesRegistry.resolveService(new ServiceKey("", d0.a(RemoveUrlQuery.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoveUrlQuery initialize$lambda$246$lambda$57() {
        return new AndroidRemoveUrlQuery();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediationDataSource initialize$lambda$246$lambda$58(ServicesRegistry servicesRegistry) {
        return new AndroidMediationDataSource((JsonStorage) servicesRegistry.resolveService(new ServiceKey("MEMORY", d0.a(JsonStorage.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PrivacyDeviceInfoDataSource initialize$lambda$246$lambda$59(ServicesRegistry servicesRegistry) {
        return new AndroidPrivacyDeviceInfoDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (FIdDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(FIdDataSource.class))), (AndroidAppSetIdDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidAppSetIdDataSource.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 initialize$lambda$246$lambda$6(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.loadCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", d0.a(ISDKDispatchers.class))), (a0) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, d0.a(a0.class))), (i1) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, d0.a(i1.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CacheDataSource initialize$lambda$246$lambda$60(ServicesRegistry servicesRegistry) {
        return new AndroidRemoteCacheDataSource((y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))), (CreateFile) servicesRegistry.resolveService(new ServiceKey("", d0.a(CreateFile.class))), (GetFileExtensionFromUrl) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetFileExtensionFromUrl.class))), (HttpClientProvider) servicesRegistry.resolveService(new ServiceKey("", d0.a(HttpClientProvider.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StaticDeviceInfoDataSource initialize$lambda$246$lambda$61(ServicesRegistry servicesRegistry) {
        return new AndroidStaticDeviceInfoDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_GL_INFO, d0.a(ByteStringDataSource.class))), (AnalyticsDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(AnalyticsDataSource.class))), (StoreDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(StoreDataSource.class))), (UnityBootConfigDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(UnityBootConfigDataSource.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))), (ShouldUseLazyStaticDeviceInfo) servicesRegistry.resolveService(new ServiceKey("", d0.a(ShouldUseLazyStaticDeviceInfo.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w3.e initialize$lambda$246$lambda$62(ServicesRegistry servicesRegistry) {
        return new FetchGLInfoDataMigration((GetOpenGLRendererInfo) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetOpenGLRendererInfo.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UniversalRequestDataSource initialize$lambda$246$lambda$63(ServicesRegistry servicesRegistry) {
        return new UniversalRequestDataSource((UniversalRequestDataStoreProvider) servicesRegistry.resolveService(new ServiceKey("", d0.a(UniversalRequestDataStoreProvider.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebviewConfigurationDataSource initialize$lambda$246$lambda$64(ServicesRegistry servicesRegistry) {
        return new WebviewConfigurationDataSource((w3.g) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_WEBVIEW_CONFIG, d0.a(w3.g.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmidManager initialize$lambda$246$lambda$65() {
        return new AndroidOmidManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SDKPropertiesManager initialize$lambda$246$lambda$66() {
        return new AndroidSDKPropertiesManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StorageManager initialize$lambda$246$lambda$67() {
        return new AndroidStorageManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 initialize$lambda$246$lambda$68(ServicesRegistry servicesRegistry) {
        return e0.b(((y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class)))).plus(e0.e()).plus(new b0(NAMED_OPTIMISTIC_SCOPE)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 initialize$lambda$246$lambda$69(ServicesRegistry servicesRegistry) {
        return e0.b(((y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class)))).plus(e0.e()).plus(new b0(NAMED_DEVICE_INFO_SCOPE)).plus((ag.h) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, d0.a(a0.class)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 initialize$lambda$246$lambda$7(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.showCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", d0.a(ISDKDispatchers.class))), (a0) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, d0.a(a0.class))), (i1) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, d0.a(i1.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WarmNonInitSignals initialize$lambda$246$lambda$70(ServicesRegistry servicesRegistry) {
        return new AndroidWarmNonInitSignals((c0) servicesRegistry.resolveService(new ServiceKey(NAMED_DEVICE_INFO_SCOPE, d0.a(c0.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))), (PrivacyDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(PrivacyDeviceInfoDataSource.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OptimisticInitializationManager initialize$lambda$246$lambda$71(ServicesRegistry servicesRegistry) {
        return new AndroidOptimisticInitializationManager((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (TriggerInitializeListener) servicesRegistry.resolveService(new ServiceKey("", d0.a(TriggerInitializeListener.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (c0) servicesRegistry.resolveService(new ServiceKey(NAMED_OPTIMISTIC_SCOPE, d0.a(c0.class))), (StaticDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(StaticDeviceInfoDataSource.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BillingClientAdapter initialize$lambda$246$lambda$72(ServicesRegistry servicesRegistry) {
        return new BillingClientAdapterFactory().createBillingClientAdapter((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductDetailsFetcher initialize$lambda$246$lambda$73(ServicesRegistry servicesRegistry) {
        return new ProductDetailsFetcherWithFallback(new CommonProductDetailsFetcher((BillingClientAdapter) servicesRegistry.resolveService(new ServiceKey("", d0.a(BillingClientAdapter.class))), "inapp"), new CommonProductDetailsFetcher((BillingClientAdapter) servicesRegistry.resolveService(new ServiceKey("", d0.a(BillingClientAdapter.class))), "subs"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TransactionEventManager initialize$lambda$246$lambda$74(ServicesRegistry servicesRegistry) {
        return new TransactionEventManager((c0) servicesRegistry.resolveService(new ServiceKey(NAMED_TRANSACTION_SCOPE, d0.a(c0.class))), (BillingClientAdapter) servicesRegistry.resolveService(new ServiceKey("", d0.a(BillingClientAdapter.class))), (GetTransactionData) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetTransactionData.class))), (GetTransactionRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetTransactionRequest.class))), (TransactionEventRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(TransactionEventRepository.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_IAP_TRANSACTION, d0.a(ByteStringDataSource.class))), (IsBillingClientAvailable) servicesRegistry.resolveService(new ServiceKey("", d0.a(IsBillingClientAvailable.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (ProductDetailsFetcher) servicesRegistry.resolveService(new ServiceKey("", d0.a(ProductDetailsFetcher.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdRepository initialize$lambda$246$lambda$75() {
        return new AndroidAdRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CacheRepository initialize$lambda$246$lambda$76(ServicesRegistry servicesRegistry) {
        return new AndroidCacheRepository((y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))), (GetCacheDirectory) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetCacheDirectory.class))), (CacheDataSource) servicesRegistry.resolveService(new ServiceKey(NAMED_LOCAL, d0.a(CacheDataSource.class))), (CacheDataSource) servicesRegistry.resolveService(new ServiceKey(NAMED_REMOTE, d0.a(CacheDataSource.class))), (Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (CleanupDirectory) servicesRegistry.resolveService(new ServiceKey("", d0.a(CleanupDirectory.class))), (DownloadPriorityQueue) servicesRegistry.resolveService(new ServiceKey("", d0.a(DownloadPriorityQueue.class))), (CreateFile) servicesRegistry.resolveService(new ServiceKey("", d0.a(CreateFile.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), (GetAssetFileName) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetAssetFileName.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetCacheDirectory initialize$lambda$246$lambda$77() {
        return new CommonGetCacheDirectory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAssetFileName initialize$lambda$246$lambda$78() {
        return new GetAssetFileName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CampaignRepository initialize$lambda$246$lambda$79(ServicesRegistry servicesRegistry) {
        return new AndroidCampaignRepository((GetSharedDataTimestamps) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetSharedDataTimestamps.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 initialize$lambda$246$lambda$8(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.transactionCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", d0.a(ISDKDispatchers.class))), (a0) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, d0.a(a0.class))), (i1) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, d0.a(i1.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeveloperConsentRepository initialize$lambda$246$lambda$80(ServicesRegistry servicesRegistry) {
        return new AndroidDeveloperConsentRepository((DeveloperConsentDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(DeveloperConsentDataSource.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeviceInfoRepository initialize$lambda$246$lambda$81(ServicesRegistry servicesRegistry) {
        return new AndroidDeviceInfoRepository((StaticDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(StaticDeviceInfoDataSource.class))), (DynamicDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(DynamicDeviceInfoDataSource.class))), (PrivacyDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(PrivacyDeviceInfoDataSource.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DiagnosticEventRepository initialize$lambda$246$lambda$82(ServicesRegistry servicesRegistry) {
        return new AndroidDiagnosticEventRepository((CoroutineTimer) servicesRegistry.resolveService(new ServiceKey("", d0.a(CoroutineTimer.class))), (GetDiagnosticEventRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetDiagnosticEventRequest.class))), (y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LegacyUserConsentRepository initialize$lambda$246$lambda$83(ServicesRegistry servicesRegistry) {
        return new AndroidLegacyUserConsentRepository((LegacyUserConsentDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(LegacyUserConsentDataSource.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediationProviderParser initialize$lambda$246$lambda$84() {
        return new CommonMediationProviderParser();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediationInfoConverter initialize$lambda$246$lambda$85(ServicesRegistry servicesRegistry) {
        return new CommonMediationInfoConverter((MediationProviderParser) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationProviderParser.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediationRepository initialize$lambda$246$lambda$86(ServicesRegistry servicesRegistry) {
        return new AndroidMediationRepository((MediationDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationDataSource.class))), (MediationProviderParser) servicesRegistry.resolveService(new ServiceKey("", d0.a(MediationProviderParser.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OpenMeasurementRepository initialize$lambda$246$lambda$87(ServicesRegistry servicesRegistry) {
        return new AndroidOpenMeasurementRepository((y) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, d0.a(y.class))), (OmidManager) servicesRegistry.resolveService(new ServiceKey("", d0.a(OmidManager.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionRepository initialize$lambda$246$lambda$88(ServicesRegistry servicesRegistry) {
        return new AndroidSessionRepository((ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_GATEWAY_CACHE, d0.a(ByteStringDataSource.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_PRIVACY, d0.a(ByteStringDataSource.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_PRIVACY_FSM, d0.a(ByteStringDataSource.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_NATIVE_CONFIG, d0.a(ByteStringDataSource.class))), (AndroidUnityInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidUnityInfoDataSource.class))), (NativeConfigurationOuterClass.NativeConfiguration) servicesRegistry.resolveService(new ServiceKey("", d0.a(NativeConfigurationOuterClass.NativeConfiguration.class))), (y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", d0.a(SendDiagnosticEvent.class))), ((GatewayUrl) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayUrl.class)))).m148unboximpl(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TransactionEventRepository initialize$lambda$246$lambda$89() {
        return new AndroidTransactionEventRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 initialize$lambda$246$lambda$9(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.ilrdCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", d0.a(ISDKDispatchers.class))), (a0) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, d0.a(a0.class))), (i1) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, d0.a(i1.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdRevenueRepository initialize$lambda$246$lambda$90() {
        return new AndroidAdRevenueRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OperativeEventRepository initialize$lambda$246$lambda$91() {
        return new OperativeEventRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExecuteAdViewerRequest initialize$lambda$246$lambda$92(ServicesRegistry servicesRegistry) {
        return new AndroidExecuteAdViewerRequest((y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))), (HttpClientProvider) servicesRegistry.resolveService(new ServiceKey("", d0.a(HttpClientProvider.class))), (GetCachedAsset) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetCachedAsset.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetByteStringId initialize$lambda$246$lambda$93() {
        return new AndroidGenerateByteStringId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidScreenshotUploader initialize$lambda$246$lambda$94(ServicesRegistry servicesRegistry) {
        return new AndroidScreenshotUploader((y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))), (HttpClientProvider) servicesRegistry.resolveService(new ServiceKey("", d0.a(HttpClientProvider.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", d0.a(SessionRepository.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", d0.a(Logger.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewScreenCapture initialize$lambda$246$lambda$95(ServicesRegistry servicesRegistry) {
        return new WebViewScreenCapture((y) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, d0.a(y.class))), (y) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, d0.a(y.class))), new AndroidViewCapturer((y) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, d0.a(y.class))), (CurrentActivityDataSource) servicesRegistry.resolveService(new ServiceKey("", d0.a(CurrentActivityDataSource.class))), 0, 4, null), (AndroidScreenshotUploader) servicesRegistry.resolveService(new ServiceKey("", d0.a(AndroidScreenshotUploader.class))), 0L, null, null, 112, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentCreation initialize$lambda$246$lambda$96() {
        return new AndroidIntentCreation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HandleOpenUrl initialize$lambda$246$lambda$97(ServicesRegistry servicesRegistry) {
        return new AndroidHandleOpenUrl((Context) servicesRegistry.resolveService(new ServiceKey("", d0.a(Context.class))), (IntentCreation) servicesRegistry.resolveService(new ServiceKey("", d0.a(IntentCreation.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Refresh initialize$lambda$246$lambda$98(ServicesRegistry servicesRegistry) {
        return new AndroidRefresh((y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (GetAdDataRefreshRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetAdDataRefreshRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_AD_REQ, d0.a(GetRequestPolicy.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayClient.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SendAdViewerRequest initialize$lambda$246$lambda$99(ServicesRegistry servicesRegistry) {
        return new AndroidSendAdViewerRequest((y) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, d0.a(y.class))), (GetAdViewerRequest) servicesRegistry.resolveService(new ServiceKey("", d0.a(GetAdViewerRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_AD_REQ, d0.a(GetRequestPolicy.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", d0.a(GatewayClient.class))));
    }

    @Override // com.unity3d.services.core.di.IServiceProvider
    public IServicesRegistry getRegistry() {
        return serviceRegistry;
    }

    @Override // com.unity3d.services.core.di.IServiceProvider
    public IServicesRegistry initialize() {
        return ServicesRegistryKt.registry(new oj(7));
    }
}
