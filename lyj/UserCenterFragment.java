package com.jjs.android.butler.ui.user.fragment;

import static com.jjshome.common.http.WapUrl.CARD_CENTER;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;

import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.jjs.android.butler.R;
import com.jjs.android.butler.ui.home.activity.MainActivity;
import com.jjs.android.butler.ui.home.activity.MyFocusActivity;
import com.jjs.android.butler.ui.user.activity.BrowsingHistoryActivity;
import com.jjs.android.butler.ui.user.activity.MyAgentListActivity;
import com.jjs.android.butler.ui.user.activity.MyEntrustRelativeActivity;
import com.jjs.android.butler.ui.user.activity.MyExclusiveCodeActivity;
import com.jjs.android.butler.ui.user.activity.PersonalDataActivity;
import com.jjs.android.butler.ui.user.activity.ReleaseEntrustActivity;
import com.jjs.android.butler.ui.user.activity.SetUpActivity;
import com.jjs.android.butler.ui.user.activity.ShunDaiBaoListActivity;
import com.jjs.android.butler.ui.user.adapter.UcMyToolsAdapter;
import com.jjs.android.butler.ui.user.adapter.UserHouseViewHolder;
import com.jjs.android.butler.ui.user.entity.BrowsingRecordBean;
import com.jjs.android.butler.ui.user.event.NewUserConfigurationResponse;
import com.jjs.android.butler.ui.user.event.ShimingRenzhengInfoResult;
import com.jjs.android.butler.ui.user.utils.TextUtil;
import com.jjs.android.butler.utils.CommonUtil;
import com.jjs.android.butler.utils.UserInformationValidityUtil;
import com.jjshome.common.adapter.CommonListAdapter;
import com.jjshome.common.base.ui.BaseApplication;
import com.jjshome.common.callback.ImChatCallback;
import com.jjshome.common.callback.ImLoginSucceedCallBack;
import com.jjshome.common.constant.Consts;
import com.jjshome.common.constant.PathConstant;
import com.jjshome.common.db.IMUserRecord;
import com.jjshome.common.db.SeeHouseRecord;
import com.jjshome.common.entity.AgentEntity;
import com.jjshome.common.entity.ButtonsEntity;
import com.jjshome.common.entity.DispatchBannerOpenEntity;
import com.jjshome.common.entity.HomeBannerEntity;
import com.jjshome.common.entity.HouseMsgEntity;
import com.jjshome.common.entity.HouseSourceType;
import com.jjshome.common.entity.LoginResult;
import com.jjshome.common.entity.NewHomeInfoEntity;
import com.jjshome.common.entity.Result;
import com.jjshome.common.entity.UserInfoEntity;
import com.jjshome.common.event.GetPhoneResult;
import com.jjshome.common.event.OnWeiXinOpenIdResult;
import com.jjshome.common.h5.CommonH5Activity;
import com.jjshome.common.h5.FaceH5Activity;
import com.jjshome.common.houseinfo.adapter.ESFAdapter;
import com.jjshome.common.houseinfo.entity.ESFEntity;
import com.jjshome.common.houseinfo.entity.MyAddHouseEntity;
import com.jjshome.common.houseinfo.entity.MyHouseAndAddHouseEntity;
import com.jjshome.common.houseinfo.entity.MyHouseAndAddHouseListResult;
import com.jjshome.common.houseinfo.entity.MyHouseEntity;
import com.jjshome.common.houseinfo.entity.XFEntity;
import com.jjshome.common.houseinfo.entity.ZFEntity;
import com.jjshome.common.houseinfo.util.HouseUtil;
import com.jjshome.common.houseinfo.util.MyAnimationDrawable;
import com.jjshome.common.http.Api;
import com.jjshome.common.http.CommonResultCallback;
import com.jjshome.common.http.Util;
import com.jjshome.common.http.WapUrl;
import com.jjshome.common.imageloader.CornerTransform;
import com.jjshome.common.immersion.ImmersionBar;
import com.jjshome.common.ocr.ui.util.DimensionUtil;
import com.jjshome.common.statistic.StatisticUtil;
import com.jjshome.common.utils.ARouterUtil;
import com.jjshome.common.utils.AppInfo;
import com.jjshome.common.utils.AppSettingUtil;
import com.jjshome.common.utils.ArouteGoActivityUtil;
import com.jjshome.common.utils.CommonUtils;
import com.jjshome.common.utils.DeviceUtil;
import com.jjshome.common.utils.DialogUtil;
import com.jjshome.common.utils.DispatchUtil;
import com.jjshome.common.utils.IntentUtil;
import com.jjshome.common.utils.JJSToast;
import com.jjshome.common.utils.MMKVUtil;
import com.jjshome.common.utils.NetWorkUtil;
import com.jjshome.common.utils.NoFastClickUtils;
import com.jjshome.common.utils.PictureDisplayerUtil;
import com.jjshome.common.utils.TimeUtil;
import com.jjshome.common.utils.ToastCompat;
import com.jjshome.common.utils.UserInfoUtil;
import com.jjshome.common.utils.VerifyUtil;
import com.jjshome.common.utils.manager.LoginOutManager;
import com.jjshome.common.utils.manager.LoginResultManager;
import com.jjshome.common.widget.LoadDataDialog;
import com.jjshome.common.widget.MyRecycleView;
import com.jjshome.common.widget.bannerview.ConvenientBanner;
import com.jjshome.common.widget.bannerview.holder.CBViewHolderCreator;
import com.jjshome.common.widget.bannerview.holder.Holder;
import com.jjshome.common.widget.bannerview.listener.OnItemClickListener;
import com.jjshome.common.widget.bannerview.listener.OnPageChangeListener;
import com.jjshome.mobile.datastatistics.DSAgent;
import com.jjshome.mobile.share.OnShareListener;
import com.jjshome.mobile.share.Share;
import com.jjshome.mobile.share.model.SocializeType;
import com.jjshome.uilibrary.common.CircleImageView;
import com.jjshome.uilibrary.magicIndicator.MagicIndicator;
import com.jjshome.uilibrary.magicIndicator.buildins.commonnavigator.CommonNavigator;
import com.jjshome.uilibrary.magicIndicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.jjshome.uilibrary.magicIndicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.jjshome.uilibrary.magicIndicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.jjshome.uilibrary.magicIndicator.buildins.commonnavigator.indicators.BitmapPagerIndicator;
import com.jjshome.uilibrary.magicIndicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.jjshome.uilibrary.magicIndicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.leyoujia.lyj.login.entity.KeyPairResult;
import com.leyoujia.lyj.login.entity.QQUserInfoEntity;
import com.leyoujia.lyj.login.ui.activity.VerificationCodeActivity;
import com.leyoujia.lyj.login.utils.LoginUtil;
import com.leyoujia.lyj.searchhouse.activity.ESFHouseDetailsActivity;
import com.leyoujia.lyj.searchhouse.activity.OwenerAddHouseActivity;
import com.leyoujia.lyj.searchhouse.activity.OwenerAddHouseDetailActivity;
import com.leyoujia.lyj.searchhouse.binder.ConfigESFListViewHolderBinder;
import com.leyoujia.lyj.searchhouse.binder.ZFConfigListViewHolderBinder;
import com.leyoujia.lyj.searchhouse.minapp.entity.MinAppList;
import com.leyoujia.lyj.searchhouse.minapp.utils.MinAppInitiate;
import com.leyoujia.lyj.searchhouse.utils.ConfigMenuClickUtil;
import com.leyoujia.lyj.searchhouse.utils.SeeHouseRecordUtils;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import okhttp3.Call;

/**
 * 用户中心新版
 */
public class UserCenterFragment extends Fragment implements LoginResultManager.LoginResultListener, View.OnClickListener, LoginOutManager.LoginOutListener {

    /**
     * 登录后的跳转处理
     */
    private int loginType;
    /**
     * 登录后跳转的类型是收藏
     */
    private static final int LOGIN_TYPE_COLLECT = 2;
    /**
     * 登录后跳转的交易
     */
    private static final int LOGIN_TYPE_JIAOYI = 3;
    /**
     * 登录后跳转的类型是邀请
     */
    private static final int LOGIN_TYPE_INVITATION = 4;
    /**
     * 登录后跳转的类型是管理房源
     */
    private static final int LOGIN_TYPE_MANAGER = 5;
    /**
     * 登录后跳转的类型是奖券中心
     */
    private static final int LOGIN_TYPE_CARD = 6;
    /**
     * 登录后跳转的看房日程
     */
    private static final int LOGIN_TYPE_KANFANG = 7;
    /**
     * 登录后跳转的我的问答
     */
    private static final int LOGIN_TYPE_WENDA = 8;
    /**
     * 登录后跳转的意见反馈
     */
    private static final int LOGIN_TYPE_FEEDBACK = 13;
    /**
     * 发布委托租
     */
    private static final int LOGIN_TYPE_ENTRUST_RENT = 14;
    /**
     * 发布委托售
     */
    private static final int LOGIN_TYPE_ENTRUST_SELL = 15;
    /**
     * 合同收据
     */
    private static final int LOGIN_TYPE_HETONG = 16;
    /**
     * 合同收据
     */
    private static final int LOGIN_TYPE_ZUYUE = 17;
    /**
     * 关注小区
     */
    private static final int LOGIN_TYPE_COLLECT_XQ = 18;
    /**
     * 添加房子
     */
    private static final int LOGIN_TYPE_ADD_HOUSE = 19;
    /**
     * 添加房子
     */
    private static final int LOGIN_TYPE_AGENT = 20;
    /**
     * 佣金折扣
     */
    private static final int LOGIN_YONGJIN_ZHEKOU = 21;
    /**
     * 进入乐乐券
     */
    private static final int LOGIN_LELE_QUAN = 22;
    /**
     * 进入乐乐券-二手房
     */
    private static final int LOGIN_LELE_QUAN_ESF = 23;
    /**
     * 进入乐乐券-租房
     */
    private static final int LOGIN_LELE_QUAN_ZF = 24;

    private NestedScrollView mNestslView;
    private View lyUserTop;
    private View lyTopLogin;
    private CircleImageView mIvUserPortrait;
    private View ivPortraitReddot;
    private TextView mTvUserName;
    private TextView mTvUserShenfen;
    private TextView mTvUserYezhu;
    private RelativeLayout rl_user_shiming;
    private TextView mTvUserShiming;
    private RelativeLayout rl_user_yezhu;
    private TextView mTvWeiMaiYezhu;
    private RelativeLayout rl_user_qiye;
    private TextView mTvUserQiye;
    private RelativeLayout rl_user_exclusive;
    private TextView tv_user_exclusive;
    private View lyTopUnlogin;
    private ImageView ivUserUnlogin;
    private ImageView ivUserUnloginWx;
    private ImageView ivUserUnloginQq;
    private ImageView mIvUserSetting;

    private TextView tvLeleQuan;
    private TextView tvZfLeleQuan;
    private TextView tvZfLeleQuanUnit;
    private TextView tvEsfLeleQuan;
    private TextView tvEsfLeleQuanUnit;
    private View lyLeleQuan;
    private View lyZfLeleQuan;
    private View lyEsfLeleQuan;
    private View lyLeleQuanAcount;

    private ConstraintLayout mLyCollectHouse;
    private View redSpotMyFocus;
    private TextView mTvCollectHouse;
    private LinearLayout mLyCollectXq;
    private TextView mTvCollectXq;
    private LinearLayout mLyBrowseRecord;
    private TextView mTvBrowseRecord;
    private LinearLayout mLyUserCard;
    private TextView mTvUserCard;
    private TextView mTvUserLookhouse;
    private TextView mTvUserEntrust;
    private TextView mTvUserRent;
    private TextView mTvUserDeal;
    private TextView mTvUserHetong;
    private LinearLayout mLyCenterInfo;
    private ConvenientBanner mUserTvBanner;
    private View mLyHouseReleaseSell;
    private View mLyHouseReleaseRent;
    private View mLyHouseDefault;
    private View mLyHouseNormal;
    private View mLyHouseReleaseAddHouse;
    private View mVLineHouseReleaseAddHouse;
    private TextView mTvHouseDefaultTitle;
    private TextView mTvHouseDefaultSubTitle;
    private TextView mTvHouseDefaultAdd;
    private TextView mTvHouseReleaseAddHouse;
    private TextView mTvHousePageIndex1;
    private LinearLayout mLlMyhouseIndicator;
    private ConvenientBanner mLvHouseNomarl;
    private ConstraintLayout mLyAgentTitle;
    private TextView mViewUserAgentTvMore;
    private CircleImageView mIvAgent;
    private TextView mTvName;
    private TextView tvAgentScoreBelow;
    private ImageView ivAgentCard;
    private TextView text_agent;
    private TextView ivAgentTag;
    private TextView mTvAgentDepartment;
    private ImageView mIvMessage;
    private ImageView mIvPhone;
    private ImageView mTvToolKefu;

    /**
     * 用户基本信息
     */
    private UserInfoEntity userInfo;

    /**
     * 邀请经纪人信息
     */
    private AgentEntity agentEntity;
    /**
     * 腰部广告
     */
    public List<NewUserConfigurationResponse.DataBean.WaistBannerBean> waistBanner;
    /**
     * 我的房子
     */
    public MyHouseAndAddHouseEntity mMyHouseEntity;
    /**
     * 优惠券数量
     */
    private int conponCount;
    /**
     * 关注小区数
     */
    private int xqCount;
    /**
     * 收藏房源数
     */
    private int houseCount;
    /**
     * 浏览记录数
     */
    private int browseCount;

    /**
     * 收藏总数 不区分类型
     */
    private int userCollectorCount;

    /**
     * 房源推荐
     */
    private MagicIndicator houseIndicator;
    private int curIndex = 0;
    private final String[] rankTitles = {"二手房推荐", "租房推荐"};
    private RecyclerView rvHouse;
    private CommonListAdapter mListAdapter;
    private MyAnimationDrawable mMyAnimationDrawable = new MyAnimationDrawable();
    private List<ESFEntity> esfRecommendList = new ArrayList<>();
    private List<ZFEntity> zfRecommendList = new ArrayList<>();

    private LinearLayout llTools;
    private MyRecycleView rvTools;
    private UcMyToolsAdapter toolsAdapter;
    private List<ButtonsEntity> toolList = new ArrayList<>();
    /**
     * 菜单一行最多个数
     */
    private final int maxMenuSize = 4;
    private LinearLayoutManager layoutManagerRecommend;
    private String currentCity = AppSettingUtil.getCityNo(BaseApplication.getInstance());//记录城市是否切换
    private final Handler mHandler = new Handler();
    private boolean isInit = true;

    public static UserCenterFragment newInstance() {

        Bundle args = new Bundle();
        UserCenterFragment fragment = new UserCenterFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_zwj_user_center, container, false);
        LoginOutManager.getInstance().registerObserver(this);
        initView(rootView);
        getUserInfo();
        queryBrowseRecord();
        getRecommendHouses();
        return rootView;
    }

    private void initView(final View rootView) {
//        llTools = rootView.findViewById(R.id.ll_tools);
//        rvTools = rootView.findViewById(R.id.rv_tools);
//        rvTools.setItemViewCacheSize(5);
//        rvTools.setNestedScrollingEnabled(false);
//        rvTools.setDrawingCacheEnabled(true);
//        rvTools.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);
//        rvTools.setHasFixedSize(true);
        GridLayoutManager layoutManager = new GridLayoutManager(getActivity(), 5) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        };
//        rvTools.setLayoutManager(layoutManager);
        toolsAdapter = new UcMyToolsAdapter(toolList);
        toolsAdapter.setOnButtonClickListener(new UcMyToolsAdapter.OnButtonClickListener() {
            @Override
            public void setOnButtonClickListener(ButtonsEntity button, View v) {
                onMenuClick(button);
            }
        });
//        rvTools.setAdapter(toolsAdapter);
        houseIndicator = rootView.findViewById(R.id.houseIndicator);
        initIndicator();
        rvHouse = rootView.findViewById(R.id.rv_house);
        registerViewHolder();
        rvHouse.setNestedScrollingEnabled(false);
        rvHouse.setHasFixedSize(true);
        rvHouse.setDrawingCacheEnabled(true);
        rvHouse.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);
        layoutManagerRecommend = new LinearLayoutManager(getContext());
        rvHouse.setLayoutManager(layoutManagerRecommend);
        rvHouse.setAdapter(mListAdapter);
        rvHouse.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                try {
                    if (getActivity() == null || getActivity().isFinishing() || getActivity().isDestroyed() || isDetached()) {
                        return;
                    }
                    if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                        Glide.with(UserCenterFragment.this.getContext()).resumeRequests();//恢复Glide加载图片
                    } else {
                        Glide.with(UserCenterFragment.this.getContext()).pauseRequests();//禁止Glide加载图片提高性能
                    }
                } catch (Exception e) {
                }
            }
        });
//        setMaxFlingVelocity(rvHomeContent,6000);//减少滑动距离减少绘制
        rvHouse.setFocusable(false);
        //取消列表动画，这样每个项刷新的时候不会闪动
        rvHouse.getItemAnimator().setAddDuration(0);
        rvHouse.getItemAnimator().setChangeDuration(0);
        rvHouse.getItemAnimator().setMoveDuration(0);
        rvHouse.getItemAnimator().setRemoveDuration(0);
        ((SimpleItemAnimator) rvHouse.getItemAnimator()).setSupportsChangeAnimations(false);
        mNestslView = rootView.findViewById(R.id.nestsl_view);
        mNestslView.setFocusable(true);
        mNestslView.setFocusableInTouchMode(true);
        mNestslView.requestFocus();

        lyUserTop = rootView.findViewById(R.id.lu_user_top);
        lyTopLogin = rootView.findViewById(R.id.ly_top_login);
        mIvUserPortrait = rootView.findViewById(R.id.iv_user_portrait);
        mIvUserPortrait.setOnClickListener(this);
        ivPortraitReddot = rootView.findViewById(R.id.iv_portrait_reddot);
        mTvUserName = rootView.findViewById(R.id.tv_user_name);
        mTvUserShenfen = rootView.findViewById(R.id.tv_user_shenfen);
        mTvUserYezhu = rootView.findViewById(R.id.tv_user_yezhu);
//        rl_user_yezhu = rootView.findViewById(R.id.rl_user_yezhu);
        mTvWeiMaiYezhu = rootView.findViewById(R.id.tv_weimai_yezhu);
//        rl_user_shiming = rootView.findViewById(R.id.rl_user_shiming);
        mTvUserShiming = rootView.findViewById(R.id.tv_user_shiming);
//        rl_user_qiye = rootView.findViewById(R.id.rl_user_qiye);
        mTvUserQiye = rootView.findViewById(R.id.tv_user_qiye);
//        rl_user_exclusive = rootView.findViewById(R.id.rl_user_exclusive);
        tv_user_exclusive = rootView.findViewById(R.id.tv_user_exclusive);

        mTvUserName.setOnClickListener(this);
        mTvUserShenfen.setOnClickListener(this);
        mTvUserYezhu.setOnClickListener(this);
        mTvUserShiming.setOnClickListener(this);
        mTvUserQiye.setOnClickListener(this);
        tv_user_exclusive.setOnClickListener(this);

        lyTopUnlogin = rootView.findViewById(R.id.ly_top_unlogin);
        ivUserUnlogin = rootView.findViewById(R.id.iv_user_unlogin);
        ivUserUnloginWx = rootView.findViewById(R.id.iv_user_unlogin_weixin);
        ivUserUnloginQq = rootView.findViewById(R.id.iv_user_unlogin_qq);
        ivUserUnlogin.setOnClickListener(this);
        ivUserUnloginWx.setOnClickListener(this);
        ivUserUnloginQq.setOnClickListener(this);

        mIvUserSetting = rootView.findViewById(R.id.iv_user_setting);
        mIvUserSetting.setOnClickListener(this);

        tvLeleQuan = rootView.findViewById(R.id.tv_lele_quan);
        tvZfLeleQuan = rootView.findViewById(R.id.tv_zf_lele_quan);
        tvZfLeleQuanUnit = rootView.findViewById(R.id.tv_zf_lele_quan_unit);
        tvEsfLeleQuan = rootView.findViewById(R.id.tv_esf_lele_quan);
        tvEsfLeleQuanUnit = rootView.findViewById(R.id.tv_esf_lele_quan_unit);
        lyLeleQuan = rootView.findViewById(R.id.ll_lele_quan);
        lyZfLeleQuan = rootView.findViewById(R.id.ly_zf_lele_quan);
        lyEsfLeleQuan = rootView.findViewById(R.id.ly_esf_lele_quan);
        lyLeleQuanAcount = rootView.findViewById(R.id.ly_lele_quan_acount);
        lyZfLeleQuan.setOnClickListener(this);
        lyEsfLeleQuan.setOnClickListener(this);
        lyLeleQuanAcount.setOnClickListener(this);

        mLyCollectHouse = rootView.findViewById(R.id.ly_collect_house);
        mTvCollectHouse = rootView.findViewById(R.id.tv_collect_house);
        mLyCollectHouse.setOnClickListener(this);

        mLyCollectXq = rootView.findViewById(R.id.ly_collect_xq);
        mTvCollectXq = rootView.findViewById(R.id.tv_collect_xq);
        mLyCollectXq.setOnClickListener(this);

        mLyBrowseRecord = rootView.findViewById(R.id.ly_browse_record);
        mTvBrowseRecord = rootView.findViewById(R.id.tv_browse_record);
        mLyBrowseRecord.setOnClickListener(this);

        mLyUserCard = rootView.findViewById(R.id.ly_user_card);
        mTvUserCard = rootView.findViewById(R.id.tv_user_card);
        mLyUserCard.setOnClickListener(this);

        mTvUserLookhouse = rootView.findViewById(R.id.tv_user_lookhouse);
        mTvUserEntrust = rootView.findViewById(R.id.tv_user_entrust);
        mTvUserRent = rootView.findViewById(R.id.tv_user_rent);
        mTvUserDeal = rootView.findViewById(R.id.tv_user_deal);
        mTvUserHetong = rootView.findViewById(R.id.tv_user_hetong);
        mTvUserLookhouse.setOnClickListener(this);
        mTvUserEntrust.setOnClickListener(this);
        mTvUserRent.setOnClickListener(this);
        mTvUserDeal.setOnClickListener(this);
        mTvUserHetong.setOnClickListener(this);

//        mLyCenterInfo = rootView.findViewById(R.id.ly_center_info);
        mUserTvBanner = rootView.findViewById(R.id.user_tv_banner);

        mLyHouseReleaseSell = rootView.findViewById(R.id.ly_house_release_sell);
        mLyHouseReleaseRent = rootView.findViewById(R.id.ly_house_release_rent);
        mLyHouseReleaseSell.setOnClickListener(this);
        mLyHouseReleaseRent.setOnClickListener(this);
        mTvHousePageIndex1 = rootView.findViewById(R.id.tv_index);
        mLlMyhouseIndicator = rootView.findViewById(R.id.ll_myhouse_indicator);
        mLvHouseNomarl = rootView.findViewById(R.id.list_house_nomarl);
        mLyHouseNormal = rootView.findViewById(R.id.ly_house_nomarl);
        mLyHouseDefault = rootView.findViewById(R.id.ly_house_default);
        mTvHouseDefaultTitle = rootView.findViewById(R.id.tv_house_default_title);
        mTvHouseDefaultSubTitle = rootView.findViewById(R.id.tv_house_default_subtitle);
        mTvHouseDefaultAdd = rootView.findViewById(R.id.tv_house_default_add);
        mLyHouseReleaseAddHouse = rootView.findViewById(R.id.ly_house_release_addhouse);
        mTvHouseReleaseAddHouse = rootView.findViewById(R.id.tv_house_release_addhouse);
        mLyHouseReleaseAddHouse.setOnClickListener(this);
        mTvHouseDefaultAdd.setOnClickListener(this);
//        mVLineHouseReleaseAddHouse = rootView.findViewById(R.id.v_house_release_addhouse);

        mLyAgentTitle = rootView.findViewById(R.id.ly_agent_title);
        mViewUserAgentTvMore = rootView.findViewById(R.id.view_user_agent_tv_more);
        mViewUserAgentTvMore.setOnClickListener(this);
        mIvAgent = rootView.findViewById(R.id.iv_agent);
        text_agent = rootView.findViewById(R.id.text_agent);
        mTvName = rootView.findViewById(R.id.tv_name);
        tvAgentScoreBelow = rootView.findViewById(R.id.tv_scroce_below);
        ivAgentCard = (ImageView) rootView.findViewById(R.id.iv_agent_card);
        ivAgentCard.setOnClickListener(this);
        ivAgentTag = rootView.findViewById(R.id.tv_agent_tag);
        mTvAgentDepartment = rootView.findViewById(R.id.tv_agent_department);
        mIvMessage = rootView.findViewById(R.id.iv_message);
        mIvPhone = rootView.findViewById(R.id.iv_phone);
        mIvAgent.setOnClickListener(this);
        mIvMessage.setOnClickListener(this);
        mIvPhone.setOnClickListener(this);

        mTvToolKefu = rootView.findViewById(R.id.tv_tool_kefu);
        mTvToolKefu.setOnClickListener(this);

        redSpotMyFocus = rootView.findViewById(R.id.red_collect_house);

        mNestslView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() {
            @Override
            public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                browse();
            }
        });
    }

    private void registerViewHolder() {
        mListAdapter = new CommonListAdapter(getContext(), new ArrayList<>());
        ConfigESFListViewHolderBinder mESFListViewHolderBinder = new ConfigESFListViewHolderBinder(getActivity(), new com.jjshome.common.houseinfo.callback.OnItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {
                try {
                    if (position < esfRecommendList.size()) {
                        ESFEntity entity = esfRecommendList.get(position);

                        HashMap<String, String> map = new HashMap<>();
                        map.put("userId", UserInfoUtil.getUserInfo(getActivity()).id + "");
                        map.put("ssId", DSAgent.getCommonHeaders().get("ssid"));
                        map.put("cityCode", entity.cityCode);
                        map.put("positionId", String.valueOf(position));
                        map.put("fhid", String.valueOf(entity.houseId));
                        map.put("housetype", "2");
                        map.put("uniquekey", entity.uniqueKey);
                        StatisticUtil.onSpecialEvent("A98224128", map);

                        Bundle bundle = new Bundle();
                        bundle.putString("houseId", String.valueOf(entity.houseId));
                        bundle.putString("houseType", String.valueOf(2));
                        bundle.putString("imageUrl", entity.imageUrl);
                        bundle.putString("collectioned", entity.collected ? "1" : "0");
                        bundle.putString("position", String.valueOf(position - 1));
                        bundle.putString("tgId", String.valueOf(entity.tgId));
                        bundle.putString("tgWorkerId", entity.tgWorkerId);
                        bundle.putParcelable("AndroidHouse", entity);
                        ArouteGoActivityUtil.goToActivity(PathConstant.HOUSE_ESF_DETAIL, bundle);

                        //保存二手房浏览
                        SeeHouseRecordUtils.saveSeeHouseRecord(getActivity(),
                                new SeeHouseRecord((long) entity.houseId,
                                        System.currentTimeMillis(), JSON.toJSONString(entity),
                                        2));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onViewClick(View view) {

            }
        }, ESFAdapter.TYPE_SAME_XQ, 1);
        mListAdapter.register(ESFEntity.class, mESFListViewHolderBinder);

        ZFConfigListViewHolderBinder mZFHomeViewBinder = new ZFConfigListViewHolderBinder(getContext(), new com.jjshome.common.houseinfo.callback.OnItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {
                try {
                    if (position < zfRecommendList.size()) {
                        ZFEntity entity = zfRecommendList.get(position);

                        HashMap<String, String> map = new HashMap<>();
                        map.put("userId", UserInfoUtil.getUserInfo(getActivity()).id + "");
                        map.put("ssId", DSAgent.getCommonHeaders().get("ssid"));
                        map.put("cityCode", entity.cityCode);
                        map.put("positionId", String.valueOf(position));
                        map.put("fhid", String.valueOf(entity.houseId));
                        map.put("housetype", "1");
                        map.put("uniquekey", entity.uniqueKey);
                        StatisticUtil.onSpecialEvent("A32337152", map);

                        Bundle bundle = new Bundle();
                        bundle.putString("houseId", String.valueOf(entity.houseId));
                        bundle.putString("houseType", String.valueOf(1));
                        bundle.putParcelable("zfHouseEntity", entity);
                        ArouteGoActivityUtil.goToActivity(PathConstant.HOUSE_ZF_DETAIL, bundle);

                        //保存租房浏览
                        SeeHouseRecordUtils.saveSeeHouseRecord(getActivity(),
                                new SeeHouseRecord((long) entity.houseId,
                                        System.currentTimeMillis(), JSON.toJSONString(entity),
                                        1));
                    }
                } catch (Exception e) {
                }
            }

            @Override
            public void onViewClick(View view) {
            }
        }, 1);
        mListAdapter.register(ZFEntity.class, mZFHomeViewBinder);
    }

    /**
     * 初始化我的工具数据
     */
    private void initToolsData() {
        try {
            NewHomeInfoEntity homePagerInfo = MMKVUtil.decodeHomeBasic();
            if (homePagerInfo != null && homePagerInfo.getGrZxListButtons() != null && homePagerInfo.getGrZxListButtons().size() > 0) {
//                llTools.setVisibility(View.VISIBLE);
                toolList = homePagerInfo.getGrZxListButtons();
                toolsAdapter.setButtonsEntities(toolList);
            } else {
//                llTools.setVisibility(View.GONE);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * 我的工具点击
     *
     * @param button
     */
    private void onMenuClick(ButtonsEntity button) {
        ConfigMenuClickUtil.getInstance().onMenuClick(getActivity(), button, HouseSourceType.UC);
    }

    /**
     * 初始化推荐房源标题
     */
    private void initIndicator() {
        if (rankTitles == null || getActivity() == null) {
            return;
        }
        final CommonNavigator commonNavigator = new CommonNavigator(getActivity());
        commonNavigator.setAdapter(new CommonNavigatorAdapter() {
            @Override
            public int getCount() {
                return rankTitles == null ? 0 : rankTitles.length;
            }

            @Override
            public IPagerTitleView getTitleView(Context context, final int index) {
                SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
                simplePagerTitleView.setText(rankTitles[index]);
                simplePagerTitleView.setNormalColor(Color.parseColor("#666666"));
                simplePagerTitleView.setPadding(DimensionUtil.dpToPx(10), 0, DimensionUtil.dpToPx(10), 0);
                simplePagerTitleView.setSelectedColor(Color.parseColor("#000000"));
                simplePagerTitleView.setNormalSize(16);
                simplePagerTitleView.setSelectedSize(16);
                simplePagerTitleView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        curIndex = index;
                        houseIndicator.onPageSelected(index);
                        commonNavigator.getPagerIndicator().onPageScrolled(index, 0, 0);

                        if (index == 0) {
                            mListAdapter.addAllItem(esfRecommendList, true);
                            StatisticUtil.onSpecialEvent("A41442560");
                        } else {
                            mListAdapter.addAllItem(zfRecommendList, true);
                            StatisticUtil.onSpecialEvent("A19287040");
                        }
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                browse();
                            }
                        }, 200);

                    }
                });
                return simplePagerTitleView;
            }

            @Override
            public IPagerIndicator getIndicator(Context context) {
                BitmapPagerIndicator indicator = new BitmapPagerIndicator(context);
                indicator.setMode(LinePagerIndicator.MODE_EXACTLY);
                indicator.setLineBitmap(R.mipmap.icon_uc_commoned_indicator);
                return indicator;
            }
        });
        houseIndicator.setNavigator(commonNavigator);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (((MainActivity) getActivity()).currentFragmentIndex != 4) {
            return;
        }
        mHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (!isInit) {
                    getUserInfo();
                }
                isInit = false;
                initToolsData();
            }
        }, 500);
        ImmersionBar.with(getActivity())
                .statusBarDarkFont(true)
                .fitsSystemWindows(false)
                .statusBarColor(R.color.trans)
                .init();
    }

    @Override
    public void onPause() {
        super.onPause();
        mHandler.removeCallbacksAndMessages(null);
    }

    @Override
    public void onDestroyView() {
        LoginResultManager.getInstance().unregisterObserver(this);
        LoginOutManager.getInstance().unregisterObserver(this);
        EventBus.getDefault().unregister(this);
        if (getActivity() != null) {
            ImmersionBar.with(getActivity()).destroy();
        }
        mMyAnimationDrawable.clear();
        mMyAnimationDrawable = null;
        mHandler.removeCallbacksAndMessages(null);
        super.onDestroyView();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden) {
            if (((MainActivity) getActivity()).currentFragmentIndex != 4) {
                return;
            }
            //为了避免lottie动画过于卡顿，接口请求做个延迟
            mHandler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    getUserInfo();
                    initToolsData();
                    if (!currentCity.equals(AppSettingUtil.getCityNo(BaseApplication.getInstance()))) {
                        currentCity = AppSettingUtil.getCityNo(BaseApplication.getInstance());
                        getRecommendHouses();
                    }
                }
            }, 500);
            ImmersionBar.with(getActivity())
                    .statusBarDarkFont(true)
                    .fitsSystemWindows(false)
                    .statusBarColor(R.color.trans)
                    .init();
        } else {
            mHandler.removeCallbacksAndMessages(null);
        }
    }

    /**
     * 设置用户信息
     */
    private void setupView() {
        if (isDetached() || getActivity() == null) {
            return;
        }
        userInfo = UserInfoUtil.getUserInfo(getActivity());
        if (UserInfoUtil.isLogin(getContext())) {
            //是否已经登录了
            lyTopUnlogin.setVisibility(View.GONE);
            lyTopLogin.setVisibility(View.VISIBLE);
            lyUserTop.setBackgroundResource(0);

            mTvUserName.setText(TextUtil.isEmpty(userInfo.nickName) ? CommonUtils.PhoneNoChange(userInfo.mobile) : userInfo.nickName);
        } else {
            if (lyTopUnlogin.getVisibility() != View.VISIBLE) {
                StatisticUtil.onSpecialEvent("A85266176");
            }
            lyTopUnlogin.setVisibility(View.VISIBLE);
            lyTopLogin.setVisibility(View.GONE);
            lyUserTop.setBackgroundResource(R.drawable.bg_user_unlogin);
        }
        PictureDisplayerUtil.display(UserInfoUtil.getUserInfo(getActivity()).portrait, mIvUserPortrait,
                R.mipmap.icon_uc_head_default, R.mipmap.icon_uc_head_default);

        if (TextUtils.isEmpty(userInfo.portrait)) {
            ivPortraitReddot.setVisibility(View.VISIBLE);
        } else {
            ivPortraitReddot.setVisibility(View.GONE);
        }
    }

    /**
     * 查询个人信息
     */
    private void getUserInfo() {
        setupView();
        if (UserInfoUtil.isLogin(BaseApplication.getInstance())) {
            getUserShimingInfo();
            getMyhouseList();
        } else {
            mLyHouseDefault.setVisibility(View.VISIBLE);
            mLyHouseNormal.setVisibility(View.GONE);
            mLyHouseReleaseAddHouse.setVisibility(View.GONE);
//            mVLineHouseReleaseAddHouse.setVisibility(View.GONE);
            if (AppSettingUtil.getCityNo(BaseApplication.getInstance()).equals(AppSettingUtil.DEFCITYNO)) {
                mTvHouseDefaultTitle.setText("添加我的房子，了解市场行情");
                mTvHouseDefaultSubTitle.setText("掌握实时小区政策变化与交易动态");
                mTvHouseDefaultAdd.setText("+立即添加");
            } else {
                mTvHouseDefaultTitle.setText("添加我的房子，了解房屋估值");
                mTvHouseDefaultSubTitle.setText("随时掌握房屋价值和市场行情走势");
                mTvHouseDefaultAdd.setText("+立即估价");
            }
            mMyHouseEntity = null;
            myHouseEntityList = null;

            //租房券
            tvZfLeleQuan.setText("-");
            tvZfLeleQuanUnit.setVisibility(View.GONE);
            //二手房券
            tvEsfLeleQuan.setText("-");
            tvEsfLeleQuanUnit.setVisibility(View.GONE);
        }
        getUserConfigurationInfo();
    }

    /**
     * 设置专属经纪人信息
     */
    private void setAgentInfo() {
        if (agentEntity != null && UserInfoUtil.isLogin(BaseApplication.getInstance())) {
            PictureDisplayerUtil.display(agentEntity.portrait, mIvAgent,
                    R.mipmap.default_agent, R.mipmap.default_agent);
            mTvName.setText(TextUtils.isEmpty(agentEntity.name) ? "暂无" : agentEntity.name);
            tvAgentScoreBelow.setText((agentEntity.score > 0 ? String.valueOf(agentEntity.score) : "5.0") + "分");
            mTvAgentDepartment.setText(TextUtils.isEmpty(agentEntity.storePlace) ? "" : agentEntity.storePlace);
            text_agent.setText("专属经纪人");
            if (TextUtil.isValidate(agentEntity.headTag)) {
                ivAgentTag.setVisibility(View.VISIBLE);
                ivAgentTag.setText(agentEntity.headTag);
            } else {
                ivAgentTag.setVisibility(View.GONE);
            }

            mLyAgentTitle.setVisibility(View.VISIBLE);
        } else {
            mLyAgentTitle.setVisibility(View.GONE);
        }
    }

    @Override
    public void onLoginSuccess(int type, String className) {
        if (getClass().getName().equalsIgnoreCase(className)) {
            //只处理自己类注册的登录回调
            switch (loginType) {
                case LOGIN_TYPE_COLLECT:
                    Bundle bundle11 = new Bundle();
                    IntentUtil.gotoActivity(getActivity(), MyFocusActivity.class, bundle11);
                    break;
                case LOGIN_TYPE_COLLECT_XQ:
                    // 跳转到我的关注小区tab页
                    Bundle bundle22 = new Bundle();
                    bundle22.putInt("toTab", 3);
                    IntentUtil.gotoActivity(getActivity(), MyFocusActivity.class, bundle22);
                    break;
                case LOGIN_TYPE_JIAOYI:
                    UserInformationValidityUtil.getUserInfoConfigurationInfo(getActivity(),"dealmain");
                    //ArouteGoActivityUtil.goToActivity(PathConstant.DEAL_MAIN);
                    break;
                case LOGIN_TYPE_HETONG:
                    Bundle bundle = new Bundle();
                    bundle.putString("url", String.format(Api.WAPS_HOST + WapUrl.WAP_MY_HETONG, UserInfoUtil.getId(BaseApplication.getInstance()) + ""));
                    bundle.putString("title", "经纪人执业认证");
                    bundle.putBoolean("showShare", false);
                    CommonH5Activity.start(getActivity(), bundle, true);
                    break;
                case LOGIN_TYPE_ZUYUE:
                    ArouteGoActivityUtil.goToActivity(PathConstant.DEAL_RENT);
                    break;
                case LOGIN_TYPE_MANAGER:
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("index", 1);
                    IntentUtil.gotoActivity(getActivity(), MyEntrustRelativeActivity.class, bundle2);
                    break;
                case LOGIN_TYPE_CARD:
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("url", Api.WAPS_HOST + CARD_CENTER);
                    bundle3.putString("title", "奖券中心");
                    bundle3.putBoolean("showShare", false);
                    CommonH5Activity.start(getContext(), bundle3, true);
                    break;
                case LOGIN_TYPE_KANFANG:
                    ArouteGoActivityUtil.goToActivity(PathConstant.LOOKHOUSE_MAIN);
                    break;
                case LOGIN_TYPE_WENDA:
                    Bundle bundle1 = new Bundle();
                    String url1 = String.format("%s%s%s", Api.WAPS_HOST, WapUrl.WAP_MY_QUESTION, "?type=xq");
                    bundle1.putString("url", url1);
                    bundle1.putString("title", "");
                    bundle1.putBoolean("showShare", false);
                    CommonH5Activity.start(getActivity(), bundle1, true);
                    break;
                case LOGIN_TYPE_ENTRUST_SELL:
                    //发布委托
                    Bundle csBundle = new Bundle();
                    csBundle.putInt("type", 2);
                    IntentUtil.gotoActivity(getActivity(), ReleaseEntrustActivity.class, csBundle);
                    break;
                case LOGIN_TYPE_ENTRUST_RENT:
                    //发布委托
                    Bundle czBundle = new Bundle();
                    czBundle.putInt("type", 1);
                    IntentUtil.gotoActivity(getActivity(), ReleaseEntrustActivity.class, czBundle);
                    break;
                case LOGIN_TYPE_FEEDBACK:
                    //意见反馈
                    Bundle fbBundle = new Bundle();
                    String url = String.format("%s%s", Api.WAPS_HOST, WapUrl.WAP_USER_FEEDBACK);
                    fbBundle.putString("url", url);
                    fbBundle.putString("title", "意见反馈");
                    fbBundle.putBoolean("showShare", false);
                    CommonH5Activity.start(getActivity(), fbBundle, true);
                    break;
                case LOGIN_TYPE_ADD_HOUSE:
                    //添加房子
                    IntentUtil.gotoActivity(getActivity(), OwenerAddHouseActivity.class);
                    break;
                case LOGIN_TYPE_AGENT:
                    IntentUtil.gotoActivity(getActivity(), MyAgentListActivity.class);
                    break;
                case LOGIN_YONGJIN_ZHEKOU:
                    Bundle bundle33 = new Bundle();
                    bundle33.putString("url", Api.WAPS_HOST + WapUrl.WAP_USER_SHENFEN);
                    bundle33.putString("title", "乐有家优惠行");
                    bundle33.putBoolean("showShare", false);
                    CommonH5Activity.start(getContext(), bundle33, true);
                    break;
                case LOGIN_LELE_QUAN:
                case LOGIN_LELE_QUAN_ESF:
                    Bundle bundle44 = new Bundle();
                    bundle44.putString("url", String.format(Api.WAPS_HOST + WapUrl.WAP_USER_LELE_QUAN, "2", AppSettingUtil.getCityNo(getActivity())));
                    bundle44.putString("title", "乐乐券");
                    bundle44.putBoolean("showShare", false);
                    CommonH5Activity.start(getContext(), bundle44, true);
                    break;
                case LOGIN_LELE_QUAN_ZF:
                    Bundle bundle55 = new Bundle();
                    bundle55.putString("url", String.format(Api.WAPS_HOST + WapUrl.WAP_USER_LELE_QUAN, "1", AppSettingUtil.getCityNo(getActivity())));
                    bundle55.putString("title", "乐乐券");
                    bundle55.putBoolean("showShare", false);
                    CommonH5Activity.start(getContext(), bundle55, true);
                    break;
                default:
                    break;
            }
            //登录以后重新显示个人信息
            getUserInfo();
            getRecommendHouses();

            //个人中心头部登录查询领券
            if (tripartiteLoginType > 0) {
                if (type != LoginResultManager.ONELOGIN_LOGIN) {
                    updateLeLeQuan();
                }
            }
        }
    }


    @Override
    public void onClick(View view) {
        if (NoFastClickUtils.isFastClick()) {
            return;
        }
        int i = view.getId();
        loginType = 0;
        tripartiteLoginType = 0;
        if (i == R.id.iv_user_portrait) {
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            StatisticUtil.onSpecialEvent(StatisticUtil.A19634432, stringMap);

            if (UserInfoUtil.isLogin(getActivity())) {
                //如果登录
                Bundle bundle = new Bundle();
                bundle.putString("certificationUrl", certificationUrl);
                IntentUtil.gotoActivity(getActivity(), PersonalDataActivity.class, bundle);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.iv_user_unlogin) {//一键登录
            tripartiteLoginType = 99;
            StatisticUtil.onSpecialEvent("A97404928");

            LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
        } else if (i == R.id.iv_user_unlogin_weixin) {//微信登录
            //微信登录
            tripartiteLoginType = LOGINWX;
            toTripartiteLogin();
        } else if (i == R.id.iv_user_unlogin_qq) {//QQ登录
            //QQ登录
            tripartiteLoginType = LOGINQQ;
            toTripartiteLogin();
        } else if (i == R.id.tv_user_name) {
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            StatisticUtil.onSpecialEvent(StatisticUtil.A78553600, stringMap);

            Bundle bundle = new Bundle();
            bundle.putString("certificationUrl", certificationUrl);
            IntentUtil.gotoActivity(getActivity(), PersonalDataActivity.class, bundle);
        } else if (i == R.id.tv_user_shenfen) {//佣金折扣标签
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("type", "1");
            StatisticUtil.onSpecialEvent("A56987392", stringMap);

            Bundle bundle3 = new Bundle();
            bundle3.putString("url", String.format(Api.WAPS_HOST + WapUrl.WAP_USER_YONGJIN, UserInfoUtil.getId(getContext()) + "", AppSettingUtil.getCityNo(getContext())));
            bundle3.putString("title", "乐有家优惠行");
            bundle3.putBoolean("showShare", true);
            CommonH5Activity.start(getContext(), bundle3, true);
//        } else if (i == R.id.tv_user_no_shenfen) {//佣金折扣标签无身份标签
//            HashMap<String, String> stringMap = new HashMap<>();
//            stringMap.put("type", "0");
//            StatisticUtil.onSpecialEvent("A56987392", stringMap);
//
//            if (UserInfoUtil.isLogin(getActivity())) {
//                Bundle bundle3 = new Bundle();
//                bundle3.putString("url", Api.WAPS_HOST + WapUrl.WAP_USER_SHENFEN);
//                bundle3.putString("title", "乐有家优惠行");
//                bundle3.putBoolean("showShare", true);
//                CommonH5Activity.start(getContext(), bundle3, true);
//            } else {
//                loginType = LOGIN_YONGJIN_ZHEKOU;
//                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
//            }
        } else if (i == R.id.tv_user_yezhu) {
            //业主认证
            Bundle bundle = new Bundle();
            bundle.putInt("index", 1);
            IntentUtil.gotoActivity(getActivity(), MyEntrustRelativeActivity.class, bundle);
        } else if (i == R.id.tv_user_shiming) {
            //实名认证
            StatisticUtil.onSpecialEvent(StatisticUtil.A22906112);
            Bundle bundle11 = new Bundle();
            bundle11.putString("url", certificationUrl);
            bundle11.putString("title", "实名认证");
            bundle11.putBoolean("showShare", false);
            FaceH5Activity.start(getActivity(), bundle11, true);
        } else if (i == R.id.tv_user_qiye) {
            //企业认证
            if (Consts.isShimingRenzheng) {
                if (Consts.isRengongShenhe) {
                    ToastCompat.makeText(getActivity(), "人工审核通过的个人认证不支持企业认证。请联系经纪人~", Toast.LENGTH_SHORT).show();
                } else {
                    Bundle bundle11 = new Bundle();
                    bundle11.putString("url", businessUrl);
                    bundle11.putString("title", "企业认证");
                    bundle11.putBoolean("showShare", false);
                    FaceH5Activity.start(getActivity(), bundle11, true);
                }

            } else {
                DialogUtil.showDialog(getActivity(), "提示", "请先完成个人认证后再完成企业认证。", "取消", "去认证", "#333333", "#E03236", new DialogUtil.onDialogCallBackListener() {
                    @Override
                    public void onClean() {

                    }

                    @Override
                    public void onOk() {
                        StatisticUtil.onSpecialEvent(StatisticUtil.A22906112);
                        Bundle bundle11 = new Bundle();
                        StringBuffer sburl = new StringBuffer();
                        sburl.append(certificationUrl).append("&jumpStatus=2");
                        bundle11.putString("url", sburl.toString());
                        bundle11.putString("title", "实名认证");
                        bundle11.putBoolean("showShare", false);
                        FaceH5Activity.start(getActivity(), bundle11, true);
                    }
                });

            }


        } else if (i == R.id.tv_user_exclusive) {
            //我的专属码
            StatisticUtil.onSpecialEvent("A71851264");
            IntentUtil.gotoActivity(getActivity(), MyExclusiveCodeActivity.class);
        } else if (i == R.id.iv_user_setting) {
            //设置
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            StatisticUtil.onSpecialEvent(StatisticUtil.A39342848, stringMap);

            IntentUtil.gotoActivity(getActivity(), SetUpActivity.class);

        } else if (i == R.id.ly_lele_quan_acount) {//点击乐乐券账户
            StatisticUtil.onSpecialEvent("A70041344");
            loginType = LOGIN_LELE_QUAN;
            if (UserInfoUtil.isLogin(getActivity())) {
                //如果登录
                Bundle bundle44 = new Bundle();
                bundle44.putString("url", String.format(Api.WAPS_HOST + WapUrl.WAP_USER_LELE_QUAN, "2", AppSettingUtil.getCityNo(getActivity())));
                bundle44.putString("title", "乐乐券");
                bundle44.putBoolean("showShare", false);
                CommonH5Activity.start(getContext(), bundle44, true);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.ly_zf_lele_quan) {//点击乐乐券租房
            StatisticUtil.onSpecialEvent("A70041344");
            loginType = LOGIN_LELE_QUAN_ZF;
            if (UserInfoUtil.isLogin(getActivity())) {
                //如果登录
                Bundle bundle44 = new Bundle();
                bundle44.putString("url", String.format(Api.WAPS_HOST + WapUrl.WAP_USER_LELE_QUAN, "1", AppSettingUtil.getCityNo(getActivity())));
                bundle44.putString("title", "乐乐券");
                bundle44.putBoolean("showShare", false);
                CommonH5Activity.start(getContext(), bundle44, true);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.ly_esf_lele_quan) {//点击乐乐券二手房
            StatisticUtil.onSpecialEvent("A70041344");
            loginType = LOGIN_LELE_QUAN_ESF;
            if (UserInfoUtil.isLogin(getActivity())) {
                //如果登录
                Bundle bundle44 = new Bundle();
                bundle44.putString("url", String.format(Api.WAPS_HOST + WapUrl.WAP_USER_LELE_QUAN, "2", AppSettingUtil.getCityNo(getActivity())));
                bundle44.putString("title", "乐乐券");
                bundle44.putBoolean("showShare", false);
                CommonH5Activity.start(getContext(), bundle44, true);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.ly_collect_house) {
            //收藏房源
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
            stringMap.put("userTel", UserInfoUtil.getPhone(BaseApplication.getInstance()));
            StatisticUtil.onSpecialEvent(StatisticUtil.A03744000, stringMap);

            loginType = LOGIN_TYPE_COLLECT;
            if (UserInfoUtil.isLogin(getActivity())) {
                //如果登录
                Bundle bundle = new Bundle();
                IntentUtil.gotoActivity(getActivity(), MyFocusActivity.class, bundle);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.ly_collect_xq) {
            //关注小区
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
            stringMap.put("userTel", UserInfoUtil.getPhone(BaseApplication.getInstance()));
            StatisticUtil.onSpecialEvent(StatisticUtil.A17665024, stringMap);

            loginType = LOGIN_TYPE_COLLECT_XQ;
            if (UserInfoUtil.isLogin(getActivity())) {
                //如果登录,跳转到我的关注小区tab页
                Bundle bundle22 = new Bundle();
                bundle22.putInt("toTab", 3);
                IntentUtil.gotoActivity(getActivity(), MyFocusActivity.class, bundle22);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.ly_browse_record) {
            //浏览记录
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
            stringMap.put("userTel", UserInfoUtil.getPhone(BaseApplication.getInstance()));
            StatisticUtil.onSpecialEvent(StatisticUtil.A52577280, stringMap);

            IntentUtil.gotoActivity(getActivity(), BrowsingHistoryActivity.class);
        } else if (i == R.id.ly_user_card) {
            //奖券中心
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
            stringMap.put("userTel", UserInfoUtil.getPhone(BaseApplication.getInstance()));
            StatisticUtil.onSpecialEvent(StatisticUtil.A53000448, stringMap);

            loginType = LOGIN_TYPE_CARD;
            if (UserInfoUtil.isLogin(getActivity())) {
                //如果登录
                Bundle bundle3 = new Bundle();
                bundle3.putString("url", Api.WAPS_HOST + CARD_CENTER);
                bundle3.putString("title", "奖券中心");
                bundle3.putBoolean("showShare", false);
                CommonH5Activity.start(getContext(), bundle3, true);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.tv_user_lookhouse) {
            //看房
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
            stringMap.put("userTel", UserInfoUtil.getPhone(BaseApplication.getInstance()));
            StatisticUtil.onSpecialEvent(StatisticUtil.A17662464, stringMap);

            loginType = LOGIN_TYPE_KANFANG;
            if (UserInfoUtil.isLogin(getActivity())) {
                ArouteGoActivityUtil.goToActivity(PathConstant.LOOKHOUSE_MAIN);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.tv_user_entrust) {
            //委托
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
            stringMap.put("userTel", UserInfoUtil.getPhone(BaseApplication.getInstance()));
            StatisticUtil.onSpecialEvent(StatisticUtil.A71788288, stringMap);

            loginType = LOGIN_TYPE_MANAGER;
            if (UserInfoUtil.isLogin(getActivity())) {
                Bundle bundle = new Bundle();
                bundle.putInt("index", 1);
                IntentUtil.gotoActivity(getActivity(), MyEntrustRelativeActivity.class, bundle);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.tv_user_rent) {
            //租约
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
            stringMap.put("userTel", UserInfoUtil.getPhone(BaseApplication.getInstance()));
            StatisticUtil.onSpecialEvent(StatisticUtil.A45462784, stringMap);

            loginType = LOGIN_TYPE_ZUYUE;
            if (UserInfoUtil.isLogin(getActivity())) {
                ArouteGoActivityUtil.goToActivity(PathConstant.DEAL_RENT);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.tv_user_deal) {
            //交易进度
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
            stringMap.put("userTel", UserInfoUtil.getPhone(BaseApplication.getInstance()));
            StatisticUtil.onSpecialEvent(StatisticUtil.A14432768, stringMap);

            loginType = LOGIN_TYPE_JIAOYI;
            if (UserInfoUtil.isLogin(getActivity())) {
                UserInformationValidityUtil.getUserInfoConfigurationInfo(getActivity(),"dealmain");
                //ArouteGoActivityUtil.goToActivity(PathConstant.DEAL_MAIN);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.tv_user_hetong) {
            //合同
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
            stringMap.put("userTel", UserInfoUtil.getPhone(BaseApplication.getInstance()));
            StatisticUtil.onSpecialEvent(StatisticUtil.A55504896, stringMap);

            loginType = LOGIN_TYPE_HETONG;
            if (UserInfoUtil.isLogin(getActivity())) {
                Bundle bundle = new Bundle();
                bundle.putString("url", String.format(Api.WAPS_HOST + WapUrl.WAP_MY_HETONG, UserInfoUtil.getId(BaseApplication.getInstance()) + ""));
                bundle.putString("title", "我的合同");
                bundle.putBoolean("showShare", false);
                CommonH5Activity.start(getActivity(), bundle, true);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.ly_house_release_sell) {
            //我的房子-出售
            StatisticUtil.onSpecialEvent(StatisticUtil.A12231936);
            //出售
            if (UserInfoUtil.isLogin(getActivity())) {
                Bundle czBundle = new Bundle();
                czBundle.putInt("type", 2);
                IntentUtil.gotoActivity(getActivity(), ReleaseEntrustActivity.class, czBundle);
            } else {
                loginType = LOGIN_TYPE_ENTRUST_SELL;
                LoginResultManager.getInstance().goToHalfLogin(this, getActivity(), "", "");
            }
        } else if (i == R.id.ly_house_release_rent) {
            //我的房子-出租
            StatisticUtil.onSpecialEvent(StatisticUtil.A38585088);
            //出租
            if (UserInfoUtil.isLogin(getActivity())) {
                Bundle czBundle = new Bundle();
                czBundle.putInt("type", 1);
                IntentUtil.gotoActivity(getActivity(), ReleaseEntrustActivity.class, czBundle);
            } else {
                loginType = LOGIN_TYPE_ENTRUST_RENT;
                LoginResultManager.getInstance().goToHalfLogin(this, getActivity(), "", "");
            }
        } else if (i == R.id.ly_house_release_addhouse) {
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
            StatisticUtil.onSpecialEvent(StatisticUtil.A51501056, stringMap);
            //添加房子
            loginType = LOGIN_TYPE_ADD_HOUSE;
            if (UserInfoUtil.isLogin(getActivity())) {//如果登录
                IntentUtil.gotoActivity(getActivity(), OwenerAddHouseActivity.class);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.tv_house_default_add) {
            StatisticUtil.onSpecialEvent(StatisticUtil.A96959744);
            //添加房子
            loginType = LOGIN_TYPE_ADD_HOUSE;
            if (UserInfoUtil.isLogin(getActivity())) {//如果登录
                IntentUtil.gotoActivity(getActivity(), OwenerAddHouseActivity.class);
            } else {
                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
            }
        } else if (i == R.id.view_user_agent_tv_more) {
            //我的经纪人查看更多
            IntentUtil.gotoActivity(getActivity(), MyAgentListActivity.class);
        } else if (i == R.id.iv_agent) {
            //我的经纪人头像
            if (agentEntity != null) {
                if (TextUtils.isEmpty(agentEntity.workerId)) {
                    //没经纪人时不允许跳转
                    CommonUtils.toast(BaseApplication.getInstance(), "暂时无法查看",
                            JJSToast.TOAST_DESC);
                    return;
                }
//                Bundle bundle = new Bundle();
//                bundle.putString("agentWorkId", agentEntity.workerId);
//                bundle.putString("agentName", agentEntity.name);
//                IntentUtil.gotoActivity(getActivity(), AgentDetailsActivity.class, bundle);
                Bundle bundle1 = new Bundle();
                bundle1.putString("url", Api.WAPS_HOST + "/wap/agent/detail/" + agentEntity.workerId);
                bundle1.putString("title", "经纪人主页");
                bundle1.putBoolean("showShare", true);
                CommonH5Activity.start(getActivity(), bundle1, true);
            }
        } else if (i == R.id.iv_agent_card) {
            //我的经纪人——执业执照
            if (agentEntity != null) {
                Bundle bundle = new Bundle();
                bundle.putString("url", String.format(Api.WAPS_HOST + WapUrl.WAP_AGENT_CARD, agentEntity.workerId));
                bundle.putString("title", "经纪人执业认证");
                bundle.putBoolean("showShare", false);
                CommonH5Activity.start(getActivity(), bundle, true);
            }
        } else if (i == R.id.iv_message) {
            //我的经纪人——IM咨询
            if (agentEntity != null) {
                HashMap<String, String> stringMap = new HashMap<>();
                stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
                stringMap.put("workerId", agentEntity.workerId);
                stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
                stringMap.put("userTel", UserInfoUtil.getPhone(BaseApplication.getInstance()));
                StatisticUtil.onSpecialEvent(StatisticUtil.A74856192, stringMap);
            }

            gotoChat(agentEntity, HouseMsgEntity.TYPE_IM_ESF_DEFAULT);
        } else if (i == R.id.iv_phone) {
            //我的经纪人——电话
            if (agentEntity != null) {
                HashMap<String, String> stringMap = new HashMap<>();
                stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
                stringMap.put("workerId", agentEntity.workerId);
                stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
                stringMap.put("userTel", UserInfoUtil.getPhone(BaseApplication.getInstance()));
                StatisticUtil.onSpecialEvent(StatisticUtil.A28745472, stringMap);

                try {
                    //主机号
                    final String phoneNum = agentEntity.mainNum;
                    //分机号
                    final String childPhoneNum = agentEntity.extNum;
                    //经济人手机号
                    final String salePhone = agentEntity.mobile;
                    if (agentEntity.state != 1) {
                        //经纪人状态 ： 1正常2冻结3拉黑
                        CommonUtils.toast(BaseApplication.getInstance(), "暂时无法联系",
                                JJSToast.TOAST_DESC);
                        return;
                    }
                    //拨打电话
                    CommonUtils.onCallAgentPhone(getActivity(), phoneNum,
                            childPhoneNum, salePhone, agentEntity.mainExtNum);
                } catch (Exception e) {
                }
            }
        } else if (i == R.id.tv_tool_kefu) {
            //客服中心
            HashMap<String, String> stringMap = new HashMap<>();
            stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
            StatisticUtil.onSpecialEvent(StatisticUtil.A32508416, stringMap);
            CommonUtils.onCallAgentPhone(getActivity(), "", "", getContext().getString(R.string.tell_phone_400), "");
        }
    }


    /**
     * 获取个人中心配置数据
     */
    private void getUserConfigurationInfo() {
        Map<String, String> params = new HashMap<>();
        params.put("version", AppInfo.getInstance(getContext()).getVersionCode());
        params.put("cityCode", AppSettingUtil.getCityNo(getContext()));
        params.put("userId", UserInfoUtil.getId(BaseApplication.getInstance()) + "");
        params.put("phone", UserInfoUtil.getPhone(BaseApplication.getInstance()));
        Util.request(Api.GETPERSONALCENTER, params, new CommonResultCallback<NewUserConfigurationResponse>(NewUserConfigurationResponse.class) {

            @Override
            public void onResult(final NewUserConfigurationResponse response) {
                if (isDetached() || getActivity() == null) {
                    return;
                }
                if (response.success && null != response.data) {
                    agentEntity = response.data.myAgent;
                    waistBanner = response.data.waistBanner;
                    conponCount = response.data.conponCount;
                    xqCount = response.data.xqCount;
                    houseCount = response.data.houseCount;
                    userCollectorCount = response.data.userCollectorCount;

                    DispatchUtil.getInstance().selectAppBanner(6, new DispatchUtil.OnDispatchBannerListener() {
                        @Override
                        public void onResult(List<DispatchBannerOpenEntity> dispatchBannerEntityList) {
                            if (dispatchBannerEntityList != null && dispatchBannerEntityList.size() > 0) {
                                if (waistBanner == null) {
                                    waistBanner = new ArrayList<>();
                                }

                                for (DispatchBannerOpenEntity entity : dispatchBannerEntityList) {
                                    if (entity != null) {
                                        NewUserConfigurationResponse.DataBean.WaistBannerBean bean = new NewUserConfigurationResponse.DataBean.WaistBannerBean();
                                        bean.setId(entity.getId());
                                        bean.setLink(entity.getUrl());
                                        bean.setUrl(entity.getRightImageUrl());
                                        bean.setFromSource("dispatch");
                                        waistBanner.add(bean);
                                        HashMap<String, String> map = new HashMap<>();
                                        map.put("ssId", TextUtils.isEmpty(DSAgent.getCommonHeaders().get("ssid")) ? "" : DSAgent.getCommonHeaders().get("ssid"));
                                        map.put("userTel", TextUtils.isEmpty(UserInfoUtil.getPhone(BaseApplication.getInstance())) ? "" : UserInfoUtil.getPhone(BaseApplication.getInstance()));
                                        map.put("sourceId", String.valueOf(entity.getId()));
                                        StatisticUtil.onSpecialEvent("A83141376", map);

                                    }
                                }
                            }
                            setUserConfigtionInfo();
                        }
                    });

                    if (!TextUtils.isEmpty(response.data.identityTagName)) {
                        mTvUserShenfen.setText(response.data.identityTagName);
                        mTvUserShenfen.setVisibility(View.VISIBLE);
                    } else {
                        mTvUserShenfen.setVisibility(View.GONE);
                    }

                    //租房券
                    if (response.data.zfHappyTicket > 0) {
                        tvZfLeleQuan.setText(response.data.zfHappyTicket + "");
                        tvZfLeleQuanUnit.setVisibility(View.VISIBLE);
                    } else {
                        tvZfLeleQuan.setText("-");
                        tvZfLeleQuanUnit.setVisibility(View.GONE);
                    }
                    //二手房券
                    if (response.data.esfHappyTicket > 0) {
                        tvEsfLeleQuan.setText(response.data.esfHappyTicket + "");
                        tvEsfLeleQuanUnit.setVisibility(View.VISIBLE);
                    } else {
                        tvEsfLeleQuan.setText("-");
                        tvEsfLeleQuanUnit.setVisibility(View.GONE);
                    }
                } else {
                    CommonUtil.reLogin(UserCenterFragment.this, getActivity(), response.errorCode, response.errorMsg, null);
                }
            }

            @Override
            public void onError(Call call, Exception e) {
                if (isDetached() || getActivity() == null) {
                    return;
                }
            }
        });
    }

    /**
     * 设置用户配置信息
     */
    private void setUserConfigtionInfo() {
        if (UserInfoUtil.isLogin(BaseApplication.getInstance())) {
            mTvCollectHouse.setText(String.valueOf(userCollectorCount));
            mTvBrowseRecord.setText(String.valueOf(browseCount));
            mTvCollectXq.setText(String.valueOf(xqCount));
            mTvUserCard.setText(String.valueOf(conponCount));
        } else {
            mTvCollectHouse.setText("-");
            mTvBrowseRecord.setText(String.valueOf(browseCount));
            mTvCollectXq.setText("-");
            mTvUserCard.setText("-");

        }
        if (waistBanner != null && waistBanner.size() > 0) {
            mUserTvBanner.setVisibility(View.VISIBLE);
            initVp();
        } else {
            mUserTvBanner.setVisibility(View.GONE);
        }

        setAgentInfo();
    }

    /**
     * 实名认证H5链接
     */
    private String certificationUrl, businessUrl;

    private void gotoChat(final AgentEntity item, final int consultType) {
        if (NetWorkUtil.isNetWorkError(BaseApplication.getInstance())) {
            //判断环信是否已经登录,如果环信已经登录，就直接发起聊天
            if (((ImChatCallback) ARouterUtil.getInterface(PathConstant.IM_CHATINTERFACE)).isLoginIn()) {
                startChat(item, consultType);
            } else {
                //设置Im登录监听
                ((ImChatCallback) ARouterUtil.getInterface(PathConstant.IM_CHATINTERFACE)).setHxLoginListener(new ImLoginSucceedCallBack() {
                    @Override
                    public void onSucceed() {
                        HashMap<String, String> dataMap = new HashMap<>();
                        dataMap.put("type", "1");
                        dataMap.put("userId", UserInfoUtil.getUserInfo(BaseApplication.getInstance()).id + "");
                        dataMap.put("imId", UserInfoUtil.getUserInfo(BaseApplication.getInstance()).imid);
                        dataMap.put("msg", "成功");
                        dataMap.put("houseType", "个人中心");
                        StatisticUtil.onSpecialEvent(StatisticUtil.A15904000, dataMap);
                        startChat(item, consultType);
                    }

                    @Override
                    public void onFailure(int errorCode) {
                        HashMap<String, String> dataMap = new HashMap<>();
                        dataMap.put("type", "0");
                        dataMap.put("userId", UserInfoUtil.getUserInfo(BaseApplication.getInstance()).id + "");
                        dataMap.put("imId", UserInfoUtil.getUserInfo(BaseApplication.getInstance()).imid);
                        dataMap.put("msg", "错误码：" + errorCode);
                        dataMap.put("houseType", "个人中心");
                        StatisticUtil.onSpecialEvent(StatisticUtil.A15904000, dataMap);

                        if (item != null) {
                            CommonUtils.onCallConsultPhone(getActivity(), item.workerId, item.mainNum, item.extNum, item.mobile, item.mainExtNum);
                        } else {
                            CommonUtils.onCallConsultPhone(getActivity(), "", "", "", "", "");
                        }
                    }
                });
                //发起IM登录
                ((ImChatCallback) ARouterUtil.getInterface(PathConstant.IM_CHATINTERFACE)).imLogin();
            }
        } else {
            CommonUtils.toast(BaseApplication.getInstance(), "网络不可用，请检查网络", JJSToast.TOAST_DESC);
        }
    }

    private void startChat(AgentEntity item, int consultType) {
        if (item != null
                && !TextUtils.isEmpty(item.workerNo)
                && !TextUtils.isEmpty(item.workerId)
                && !TextUtils.isEmpty(item.name)) {
            if (item.state != 1) {
                //经纪人状态 ： 1正常2冻结3拉黑
                CommonUtils.toast(BaseApplication.getInstance(), "暂时无法联系",
                        JJSToast.TOAST_DESC);
                return;
            }

            String tags = "";
            if (item.tagsNew != null && item.tagsNew.size() > 0) {
                tags = item.tagsNew.get(0);
            }
            IMUserRecord mIMUserRecord = new IMUserRecord(null, item.workerNo, item.workerId,
                    item.name, item.storePlace, item.portrait, item.mobile,
                    item.mainNum, item.extNum, item.mainExtNum, tags);
            mIMUserRecord.setScore(HouseUtil.formantOnlyOneDot(item.score));
            ((ImChatCallback) ARouterUtil.getInterface(PathConstant.IM_CHATINTERFACE)).toAgentCouslt(this, getActivity(), mIMUserRecord, null);

            CommonUtils.saveUserConsultInfo(item.workerNo);
        } else {
            CommonUtils.toast(BaseApplication.getInstance(), "经纪人信息不全",
                    JJSToast.TOAST_ERROR);
        }
    }

    private List<MyHouseAndAddHouseEntity> myHouseEntityList;

    /**
     * 获取我的房源
     */
    public void getMyhouseList() {
        Map<String, String> params = new HashMap<>();
        params.put("mobile", UserInfoUtil.getUserInfo(getContext()).mobile);
        params.put("userId", UserInfoUtil.getId(getContext()) + "");
        VerifyUtil.getKeyMap(getContext(), params);
        Util.request(Api.OWNER_MY_HOUSE_AND_RELEASE_HOUSE, params, new CommonResultCallback<MyHouseAndAddHouseListResult>(MyHouseAndAddHouseListResult.class) {
            @Override
            public void onResult(MyHouseAndAddHouseListResult response) {
                if (isDetached() || getActivity() == null) {
                    return;
                }
                List<MyHouseAndAddHouseEntity> entities = new ArrayList<>();
                if (response != null && response.success) {
                    if (response.data != null) {
                        if (response.data.houseInfoList != null && response.data.houseInfoList.size() > 0) {
                            for (MyAddHouseEntity entity : response.data.houseInfoList) {
                                MyHouseAndAddHouseEntity myHouseAndAddHouseEntity = new MyHouseAndAddHouseEntity();
                                myHouseAndAddHouseEntity.type = 1;
                                myHouseAndAddHouseEntity.houseInfoEntity = entity;
                                myHouseAndAddHouseEntity.updateTime = entity.updateDate;
                                entities.add(myHouseAndAddHouseEntity);
                            }
                        }
                        if (response.data.entrustList != null && response.data.entrustList.size() > 0) {
                            for (MyHouseEntity entity : response.data.entrustList) {
                                MyHouseAndAddHouseEntity myHouseAndAddHouseEntity = new MyHouseAndAddHouseEntity();
                                myHouseAndAddHouseEntity.type = 2;
                                myHouseAndAddHouseEntity.entrustEntity = entity;
                                myHouseAndAddHouseEntity.updateTime = entity.updateTime;
                                entities.add(myHouseAndAddHouseEntity);
                            }
                        }
                    }
                    if (entities.size() > 0) {
                        MyHouseAndAddHouseEntity myHouseAndAddHouseEntity = new MyHouseAndAddHouseEntity();
                        myHouseAndAddHouseEntity.type = 3;
                        myHouseAndAddHouseEntity.updateTime = -1;
                        entities.add(myHouseAndAddHouseEntity);

                        Collections.sort(entities, new Comparator<MyHouseAndAddHouseEntity>() {
                            @Override
                            public int compare(MyHouseAndAddHouseEntity entity1, MyHouseAndAddHouseEntity entity2) {
                                if (entity2.updateTime - entity1.updateTime > 0) {
                                    return 1;
                                } else if (entity2.updateTime - entity1.updateTime < 0) {
                                    return -1;
                                } else {
                                    return 0;
                                }
                            }
                        });

                        if (myHouseEntityList == null) {
                            myHouseEntityList = new ArrayList<>();
                            myHouseEntityList.addAll(entities);
                            setMyHouseInfo(myHouseEntityList);
                        } else {
                            if (myHouseEntityList.size() == entities.size()) {
                                myHouseEntityList.clear();
                                myHouseEntityList.addAll(entities);
                                mLvHouseNomarl.notifyItemRangeChanged(0, myHouseEntityList.size());
                            } else {
                                myHouseEntityList.clear();
                                myHouseEntityList.addAll(entities);
                                setMyHouseInfo(myHouseEntityList);
                            }
                        }

                        mLyHouseDefault.setVisibility(View.GONE);
                        mLyHouseNormal.setVisibility(View.VISIBLE);
                        mLyHouseReleaseAddHouse.setVisibility(View.VISIBLE);
//                        mVLineHouseReleaseAddHouse.setVisibility(View.VISIBLE);
                        if (AppSettingUtil.getCityNo(BaseApplication.getInstance()).equals(AppSettingUtil.DEFCITYNO)) {
                            mTvHouseReleaseAddHouse.setText("添加房产");
                        } else {
                            mTvHouseReleaseAddHouse.setText("房屋估值");
                        }

                        mLlMyhouseIndicator.setVisibility(View.VISIBLE);
                        mLlMyhouseIndicator.removeAllViews();
                        //创建标点
                        View view = new View(BaseApplication.getInstance());
                        LinearLayout.LayoutParams layoutParams =
                                new LinearLayout.LayoutParams(DeviceUtil.dip2px(BaseApplication.getInstance(), 5),
                                        DeviceUtil.dip2px(BaseApplication.getInstance(), 3));
                        view.setLayoutParams(layoutParams);
                        view.setBackgroundResource(R.drawable.bg_user_myhouse_indicator_checked);
                        mLlMyhouseIndicator.addView(view);
                        //长度最多是20个游标的长度
                        if (entities.size() > 20) {
                            mLlMyhouseIndicator.getLayoutParams().width = DeviceUtil.dip2px(BaseApplication.getInstance(), 100);
                        } else {
                            mLlMyhouseIndicator.getLayoutParams().width = entities.size() * DeviceUtil.dip2px(BaseApplication.getInstance(), 5);
                        }
                    } else {
                        mLlMyhouseIndicator.setVisibility(View.GONE);

                        mLyHouseDefault.setVisibility(View.VISIBLE);
                        mLyHouseNormal.setVisibility(View.GONE);
                        mLyHouseReleaseAddHouse.setVisibility(View.GONE);
//                        mVLineHouseReleaseAddHouse.setVisibility(View.GONE);
                        if (AppSettingUtil.getCityNo(BaseApplication.getInstance()).equals(AppSettingUtil.DEFCITYNO)) {
                            mTvHouseDefaultTitle.setText("添加我的房子，了解市场行情");
                            mTvHouseDefaultSubTitle.setText("掌握实时小区政策变化与交易动态");
                            mTvHouseDefaultAdd.setText("+立即添加");
                        } else {
                            mTvHouseDefaultTitle.setText("添加我的房子，了解房屋估值");
                            mTvHouseDefaultSubTitle.setText("随时掌握房屋价值和市场行情走势");
                            mTvHouseDefaultAdd.setText("+立即估价");
                        }
                        mMyHouseEntity = null;
                        myHouseEntityList = null;
                    }
                }
            }

            @Override
            public void onError(Call call, Exception e) {
            }
        });
    }

    /**
     * 设置我的房源信息
     *
     * @param datas
     */
    private void setMyHouseInfo(List<MyHouseAndAddHouseEntity> datas) {
        if (datas != null && datas.size() > 0) {
            if (datas.size() > 1) {
                mTvHousePageIndex1.setText(String.format(Locale.CHINESE, "1/%d", datas.size() - 1));
                mTvHousePageIndex1.setVisibility(View.VISIBLE);
            } else {
                mTvHousePageIndex1.setVisibility(View.INVISIBLE);
            }
            mLvHouseNomarl.setPages(new CBViewHolderCreator() {
                @Override
                public Holder createHolder(View itemView) {
                    return new UserHouseViewHolder(itemView, datas.size(), new UserHouseViewHolder.OnUserHouseItemClickListener() {
                        @Override
                        public void onSellHouse(int position) {
                            if (position < 0) {
                                return;
                            }
                            try {
                                HashMap<String, String> stringMap = new HashMap<>();
                                stringMap.put("fhId", myHouseEntityList.get(position).houseInfoEntity.fhId + "");
                                stringMap.put("userId", UserInfoUtil.getId(BaseApplication.getInstance()) + "");
                                StatisticUtil.onSpecialEvent(StatisticUtil.A56907520, stringMap);
                            } catch (Exception e) {
                            }

                            Bundle czBundle = new Bundle();
                            czBundle.putInt("type", 2);
                            czBundle.putParcelable("houseInfo", myHouseEntityList.get(position).houseInfoEntity);
                            IntentUtil.gotoActivity(getActivity(), ReleaseEntrustActivity.class, czBundle);
                        }

                        @Override
                        public void onGuanLiHouse(int position) {
                            if (position < 0) {
                                return;
                            }
                            mMyHouseEntity = datas.get(position);

                            if (mMyHouseEntity != null) {
                                if (mMyHouseEntity.type == 1) {
                                    //我添加的房子
                                } else if (mMyHouseEntity.type == 2) {
                                    //我的房源
                                    MyHouseEntity houseEntity = mMyHouseEntity.entrustEntity;
                                    //已撤销的房源不能点击
                                    if (houseEntity.gpState != 2) {
                                        //成交中和已成交状态要跳转交易列表
                                        if (houseEntity.gpState == 3 || houseEntity.gpState == 4) {
                                            ArouteGoActivityUtil.goToActivity(PathConstant.DEAL_MAIN);
                                            return;
                                        }
                                        Bundle czBundle = new Bundle();
                                        czBundle.putInt("type", houseEntity.rsType);
                                        czBundle.putParcelable("houseInfo", mMyHouseEntity.houseInfoEntity);
                                        IntentUtil.gotoActivity(getActivity(), ReleaseEntrustActivity.class, czBundle);
                                        return;
                                    }
                                    if (houseEntity.rsType == 2) {
                                        Bundle bundle1 = new Bundle();
                                        bundle1.putString("url", Api.WAPS_HOST + "/front-wap/ownerHome?fhId=" + houseEntity.houseId);
                                        bundle1.putString("title", "业主自助");
                                        bundle1.putBoolean("showShare", false);
                                        CommonH5Activity.start(getActivity(), bundle1, true);
                                    } else {
                                        String workerId = "";
                                        if (houseEntity.agent != null) {
                                            workerId = houseEntity.agent.workerId;
                                        }
                                        if (!CommonUtils.isOnLineRelease()) {
                                            MinAppInitiate.getInstance().startMinAppDetail(getActivity(), Consts.MINI_OWENER_OFFLINE, "", "", "", "", String.format("index.html?houseId=%s&entrustId=%s&rsType=%s&workerId=%s&userId=%s&ssid=%s", houseEntity.houseId + "", houseEntity.entrustId + "", houseEntity.rsType + "", workerId, UserInfoUtil.getId(BaseApplication.getInstance()), DSAgent.getCommonHeaders().get("ssid")));
                                        } else {
                                            MinAppInitiate.getInstance().startMinAppDetail(getActivity(), Consts.MINI_OWENER_ONLINE, "", "", "", "", String.format("index.html?houseId=%s&entrustId=%s&rsType=%s&workerId=%s&userId=%s&ssid=%s", houseEntity.houseId + "", houseEntity.entrustId + "", houseEntity.rsType + "", workerId, UserInfoUtil.getId(BaseApplication.getInstance()), DSAgent.getCommonHeaders().get("ssid")));
                                        }
                                    }
                                }
                            }
                        }

                        @Override
                        public void onAddHouse(int position) {
                            StatisticUtil.onSpecialEvent(StatisticUtil.A96959744);

                            loginType = LOGIN_TYPE_ADD_HOUSE;
                            if (UserInfoUtil.isLogin(getActivity())) {//如果登录
                                IntentUtil.gotoActivity(getActivity(), OwenerAddHouseActivity.class);
                            } else {
                                LoginResultManager.getInstance().goToHalfLogin(UserCenterFragment.this, getActivity(), "", "");
                            }
                        }
                    });
                }

                @Override
                public int getLayoutId() {
                    return R.layout.item_user_center_house;
                }
            }, datas);
            mLvHouseNomarl.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public void onItemClick(int position) {
                    if (position < 0) {
                        return;
                    }

                    mMyHouseEntity = datas.get(position);

                    if (mMyHouseEntity != null) {
                        if (mMyHouseEntity.type == 1) {
                            HashMap<String, String> stringMap = new HashMap<>();
                            stringMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
                            StatisticUtil.onSpecialEvent(StatisticUtil.A92645888, stringMap);

                            //我添加的房子
                            Bundle bundle = new Bundle();
                            bundle.putString("id", mMyHouseEntity.houseInfoEntity.id + "");
                            IntentUtil.gotoActivity(getActivity(), OwenerAddHouseDetailActivity.class, bundle);
                        } else if (mMyHouseEntity.type == 2) {
                            StatisticUtil.onSpecialEvent("A79219968");
                            //我的房源
                            MyHouseEntity houseEntity = mMyHouseEntity.entrustEntity;
                            //已撤销的房源不能点击
                            if (houseEntity.gpState != 2) {
                                //成交中和已成交状态要跳转交易列表
                                if (houseEntity.gpState == 3 || houseEntity.gpState == 4) {
                                    ArouteGoActivityUtil.goToActivity(PathConstant.DEAL_MAIN);
                                    return;
                                }
                                Bundle czBundle = new Bundle();
                                czBundle.putInt("type", houseEntity.rsType);
                                czBundle.putParcelable("houseInfo", mMyHouseEntity.houseInfoEntity);
                                IntentUtil.gotoActivity(getActivity(), ReleaseEntrustActivity.class, czBundle);
                                return;
                            }
                            if (houseEntity.rsType == 2) {
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("url", Api.WAPS_HOST + "/front-wap/ownerHome?fhId=" + houseEntity.houseId);
                                bundle1.putString("title", "业主自助");
                                bundle1.putBoolean("showShare", false);
                                CommonH5Activity.start(getActivity(), bundle1, true);
                            } else {
                                String workerId = "";
                                if (houseEntity.agent != null) {
                                    workerId = houseEntity.agent.workerId;
                                }
                                if (!CommonUtils.isOnLineRelease()) {
                                    MinAppInitiate.getInstance().startMinAppDetail(getActivity(), Consts.MINI_OWENER_OFFLINE, "", "", "", "", String.format("index.html?houseId=%s&entrustId=%s&rsType=%s&workerId=%s&userId=%s&ssid=%s", houseEntity.houseId + "", houseEntity.entrustId + "", houseEntity.rsType + "", workerId, UserInfoUtil.getId(BaseApplication.getInstance()), DSAgent.getCommonHeaders().get("ssid")));
                                } else {
                                    MinAppInitiate.getInstance().startMinAppDetail(getActivity(), Consts.MINI_OWENER_ONLINE, "", "", "", "", String.format("index.html?houseId=%s&entrustId=%s&rsType=%s&workerId=%s&userId=%s&ssid=%s", houseEntity.houseId + "", houseEntity.entrustId + "", houseEntity.rsType + "", workerId, UserInfoUtil.getId(BaseApplication.getInstance()), DSAgent.getCommonHeaders().get("ssid")));
                                }
                            }
                        }
                    }
                }
            });
            mLvHouseNomarl.setOnPageChangeListener(new OnPageChangeListener() {
                @Override
                public void onScrollStateChanged(RecyclerView recyclerView, int newState) {

                }

                @Override
                public void onScrolled(RecyclerView recyclerView, int dx, int dy) {

                }

                @Override
                public void onPageSelected(int index) {
                    if (index != datas.size() - 1) {
                        //最后一张不展示下标
                        mTvHousePageIndex1.setText(String.format(Locale.CHINESE, "%d/%d", index + 1, datas.size() - 1));
                        mTvHousePageIndex1.setVisibility(View.VISIBLE);
                    } else {
                        mTvHousePageIndex1.setVisibility(View.INVISIBLE);
                    }

                    View view = mLlMyhouseIndicator.getChildAt(0);
                    if (view != null) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                        layoutParams.leftMargin = index * (mLlMyhouseIndicator.getWidth() / datas.size());
                        view.setLayoutParams(layoutParams);
                    }
                }
            });
            mLyHouseNormal.setVisibility(View.VISIBLE);
        } else {
            mLyHouseNormal.setVisibility(View.GONE);
        }
    }

    /**
     * 初始化广告栏banner滚动
     */
    private void initVp() {
        int deviceWidth = DeviceUtil.getScreenWidth(getActivity());
        int actclHeight = DimensionUtil.dpToPx(67);
        mUserTvBanner.setWidthAndHeight(deviceWidth, actclHeight);
        mUserTvBanner.setPages(
                        new CBViewHolderCreator() {
                            @Override
                            public ItemViewHolder createHolder(View itemView) {
                                return new ItemViewHolder(itemView);
                            }

                            @Override
                            public int getLayoutId() {
                                return R.layout.item_config_esf_banner;
                            }
                        }, waistBanner)
                //设置两个点图片作为翻页指示器，不设置则没有指示器，可以根据自己需求自行配合自己的指示器,不需要圆点指示器可用不设
                .setPageIndicator(new int[]{R.drawable.config_esf_banner_point_nor, R.drawable.config_esf_banner_point_sel})
                .setOnItemClickListener(new com.jjshome.common.widget.bannerview.listener.OnItemClickListener() {
                    @Override
                    public void onItemClick(int position) {

                        NewUserConfigurationResponse.DataBean.WaistBannerBean bannerEntity = waistBanner.get(position);
                        //用户腰部广告
                        if (bannerEntity == null) {
                            return;
                        }
                        if ("dispatch".equals(bannerEntity.getFromSource())) {
                            HashMap<String, String> map = new HashMap<>();
                            map.put("ssId", TextUtils.isEmpty(DSAgent.getCommonHeaders().get("ssid")) ? "" : DSAgent.getCommonHeaders().get("ssid"));
                            map.put("userTel", TextUtils.isEmpty(UserInfoUtil.getPhone(BaseApplication.getInstance())) ? "" : UserInfoUtil.getPhone(BaseApplication.getInstance()));
                            map.put("sourceId", String.valueOf(bannerEntity.getId()));
                            StatisticUtil.onSpecialEvent("A20320000", map);
                        } else {
                            if (TextUtil.isValidate(bannerEntity.getUniqueKey())) {
                                HashMap<String, String> stringMap = new HashMap<>();
                                stringMap.put("userId", UserInfoUtil.getId(getContext()) + "");
                                stringMap.put("adId", bannerEntity.getId() + "");
                                StatisticUtil.onSpecialEvent(bannerEntity.getUniqueKey(), stringMap);
                            }
                        }

                        if (!TextUtils.isEmpty(bannerEntity.getLink())) {
                            String url = bannerEntity.getLink();
                            if (url.contains("/toInvite")) {
                                //邀请用户，跳老版本
                                MinAppList minAppList = new MinAppList();
                                //线下测试是24，线上测试和生产环境是3
                                if (!CommonUtils.isOnLineRelease()) {
                                    //线下测试
                                    minAppList.setId(Consts.MINI_INVITE_OFFLINE);
                                } else {
                                    minAppList.setId(Consts.MINI_INVITE_ONLINE);
                                }
                                minAppList.setIcon("");
                                minAppList.setName("");
                                MinAppInitiate.getInstance().startMinApp(getActivity(), minAppList, minAppList.getId(), minAppList.getIcon(), minAppList.getName());
                            } else if (url.contains("/toZhaoPin")) {
                                CommonUtils.gotoHRWXMiniProgram("/pages/index/index", CommonUtils.isOnLineRelease());
                            } else if (url.contains("/shunDaiBao")) {
                                //贷款服务
                                IntentUtil.gotoActivity(getActivity(), ShunDaiBaoListActivity.class);
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putString("url", bannerEntity.getLink());
                                bundle.putString("title", "");
                                CommonH5Activity.start(getContext(), bundle, true);
                            }

                        }

                    }
                });
        if (waistBanner.size() > 1) {
            mUserTvBanner.setPointViewVisible(true);
            mUserTvBanner.setCanLoop(true);
            if (!mUserTvBanner.isTurning()) {
                startLoop(true);
            }
        } else {
            mUserTvBanner.setPointViewVisible(false);
            mUserTvBanner.setCanLoop(false);
            if (mUserTvBanner.isTurning()) {
                startLoop(false);
            }
        }
    }

    /**
     * 是否开始轮播
     *
     * @param loop
     */
    public void startLoop(boolean loop) {
        try {
            if (waistBanner.size() > 1) {
                mUserTvBanner.stopTurning();
                if (loop) {
                    mUserTvBanner.startTurning(3000);
                }
            }
        } catch (Exception e) {
        }
    }

    @Override
    public void onLoginOut() {
        mTvUserShenfen.setVisibility(View.GONE);
        getRecommendHouses();
    }

    /**
     * 线程获取浏览记录
     */
    class BrowsingRecordAsyncTask extends AsyncTask<Void, Void, List<BrowsingRecordBean>> {
        @Override
        protected List<BrowsingRecordBean> doInBackground(Void... params) {
            isBrowsing = true;
            List<SeeHouseRecord> seeHouseRecordList = SeeHouseRecordUtils.getSeeHouseRecordList(getActivity());
            List<BrowsingRecordBean> dataList = new ArrayList<>();
            if (seeHouseRecordList != null && seeHouseRecordList.size() > 0) {
                for (SeeHouseRecord seeHouseRecord : seeHouseRecordList) {
                    BrowsingRecordBean browsingRecordBean = new BrowsingRecordBean();
                    long intervalTime = TimeUtil.getTodayOrYesterday(seeHouseRecord.getCreateTime());
                    if (seeHouseRecord.getHouseType() == 1) {
                        browsingRecordBean.zfItemEntity = JSON.parseObject(seeHouseRecord.getJsonData(), ZFEntity.class);
                    } else if (seeHouseRecord.getHouseType() == 2) {
                        browsingRecordBean.esfItemEntity = JSON.parseObject(seeHouseRecord.getJsonData(), ESFEntity.class);
                    } else {
                        browsingRecordBean.xfItemEntity = JSON.parseObject(seeHouseRecord.getJsonData(), XFEntity.class);
                    }
                    if (intervalTime <= 0 && intervalTime >= -31) {
                        dataList.add(browsingRecordBean);
                    }
                }
            }
            return dataList;
        }

        @Override
        protected void onPostExecute(List<BrowsingRecordBean> newList) {
            super.onPostExecute(newList);
            if (isDetached() || getActivity() == null) {
                return;
            }
            if (newList != null && newList.size() > 0) {
                browseCount = newList.size();
                mTvBrowseRecord.setText(String.valueOf(browseCount));
            }
            isBrowsing = false;
        }
    }

    /**
     * 是否正在查询
     */
    private boolean isBrowsing = false;

    /**
     * 查询用户浏览记录
     */
    public void queryBrowseRecord() {
        if (!isBrowsing) {
            new BrowsingRecordAsyncTask().execute();
        }
    }

    /**
     * 获取用户实名认证信息
     */
    public void getUserShimingInfo() {
        HashMap<String, String> params = new HashMap<>();
        params.put("mobile", UserInfoUtil.getPhone(BaseApplication.getInstance()));
        VerifyUtil.getKeyMap(getContext(), params);
        Util.request(Api.GETAUTHENTICATIONINFO, params, new CommonResultCallback<ShimingRenzhengInfoResult>(ShimingRenzhengInfoResult.class) {

            @Override
            public void onResult(ShimingRenzhengInfoResult response) {
                Consts.isRengongShenhe = false;
                Consts.isShimingRenzheng = false;
                if (getActivity() == null || getActivity().isFinishing()) {
                    return;
                }
                if (response != null && response.success && response.data != null) {
                    certificationUrl = response.data.certificationUrl;
                    businessUrl = response.data.businessUrl;
                    if (response.data.authenticationInfo != null) {
                        if (response.data.authenticationInfo.verifiedWay == 4) {
                            Consts.isRengongShenhe = true;
                            mTvUserShiming.setText("实名认证");
                        }
                        if (response.data.authenticationInfo.threeAuthStatus == 2 || response.data.authenticationInfo.threeAuthStatus == 5) {
                            Consts.isShimingRenzheng = true;
                            String mTvUserShimingStr = response.data.authenticationInfo.name;
                            if (!TextUtils.isEmpty(mTvUserShimingStr)) {
                                if (mTvUserShimingStr.length() > 1) {
                                    mTvUserShimingStr = mTvUserShimingStr.charAt(0) + "*";
                                }
                                mTvUserShiming.setText(mTvUserShimingStr);
                            }
                        } else {
                            mTvUserShiming.setText("实名认证");
                        }

                    } else {
                        mTvUserShiming.setText("实名认证");
                    }
                    if (!TextUtils.isEmpty(response.data.businessAuthenticationInfo)) {
                        try {
                            JSONObject jsonObject = JSON.parseObject(response.data.businessAuthenticationInfo);
                            String data = jsonObject.getString("data");
                            JSONObject dataJson = JSON.parseObject(data);
                            boolean enterpriseAuth = dataJson.getBoolean("enterpriseAuth");
                            String enterpriseAuthName = dataJson.getString("enterpriseAuthName");
                            if (enterpriseAuth && !TextUtils.isEmpty(enterpriseAuthName)) {
                                if (enterpriseAuthName.length() > 4) {
                                    enterpriseAuthName = enterpriseAuthName.substring(0, 4) + "*";
                                }
                                mTvUserQiye.setText(enterpriseAuthName);
                            } else {
                                mTvUserQiye.setText("企业认证");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            mTvUserQiye.setText("企业认证");
                        }

                    } else {
                        mTvUserQiye.setText("企业认证");
                    }
//                    if (response.data.entrustUser) {
//                        rl_user_yezhu.setVisibility(View.VISIBLE);
//                    } else {
//                        rl_user_yezhu.setVisibility(View.GONE);
//                    }
                }
            }

            @Override
            public void onError(Call call, Exception e) {
                Consts.isRengongShenhe = false;
                Consts.isShimingRenzheng = false;
            }
        });
    }

    /**
     * 获取推荐房源
     */
    public void getRecommendHouses() {
        HashMap<String, String> params = new HashMap<>();
        params.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
        Util.request(Api.GET_RECOMMED_HOUSES, params, new CommonResultCallback<Result>(Result.class) {

            @Override
            public void onResult(Result response) {
                if (getActivity() == null || getActivity().isFinishing()) {
                    return;
                }
                esfViews.clear();
                zfViews.clear();
                if (response != null && response.success && response.data != null) {

                    String esfJson = response.data.getString("esfs");
                    if (!TextUtil.isEmpty(esfJson)) {
                        esfRecommendList = JSON.parseArray(esfJson, ESFEntity.class);
                    }
                    String zfJson = response.data.getString("zfs");
                    if (!TextUtil.isEmpty(zfJson)) {
                        zfRecommendList = JSON.parseArray(zfJson, ZFEntity.class);
                    }
                    if (curIndex == 0) {
                        mListAdapter.addAllItem(esfRecommendList, true);
                    } else {
                        mListAdapter.addAllItem(zfRecommendList, true);
                    }
                    rvHouse.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                        @Override
                        public void onGlobalLayout() {
                            browse();
                            rvHouse.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        }
                    });
                }
            }

            @Override
            public void onError(Call call, Exception e) {
                esfViews.clear();
                zfViews.clear();
            }
        });
    }

    /**
     * 轮播图
     */
    class ItemViewHolder extends Holder<NewUserConfigurationResponse.DataBean.WaistBannerBean> {
        private ImageView imageView;

        public ItemViewHolder(View itemView) {
            super(itemView);
        }

        @Override
        protected void initView(View itemView) {
            imageView = itemView.findViewById(R.id.iv_home_ad_type1);
        }

        @Override
        public void updateUI(NewUserConfigurationResponse.DataBean.WaistBannerBean entity) {
            String imageUrl = entity == null || TextUtils.isEmpty(entity.getUrl()) ? "" : entity.getUrl();

            //设置图片圆角角度
            CornerTransform roundedCorners = new CornerTransform(BaseApplication.getInstance(), DeviceUtil.dip2px(BaseApplication.getInstance(), 8));
            roundedCorners.setExceptCorner(false, false, false, false);
            RequestOptions options = new RequestOptions().placeholder(R.mipmap.icon_focus_default_photo).transform(roundedCorners).dontAnimate();
            if (!TextUtils.isEmpty(imageUrl)) {
                Glide.with(BaseApplication.getInstance())
                        .asBitmap()
                        .load(imageUrl)
                        .apply(options)
                        .into(imageView);
            }
        }
    }


    private final List<View> esfViews = new ArrayList<>();
    private final List<View> zfViews = new ArrayList<>();

    /**
     * 曝光的页面在屏幕内，就记录曝光信息
     */
    private void browse() {
        try {
            Rect scrollBounds = new Rect();
            mNestslView.getHitRect(scrollBounds);
            if (curIndex == 0) {
                if (esfRecommendList.size() == 0) {
                    return;
                }
                int index = 0;
                if (layoutManagerRecommend != null) {
                    index = layoutManagerRecommend.findLastVisibleItemPosition();
                }
                if (esfViews.size() == 0) {
                    for (int i = 0; i <= index; i++) {
                        esfViews.add(rvHouse.getChildAt(i));
                    }
                }
                for (int i = 0; i < esfViews.size(); i++) {
                    View view = esfViews.get(i);
                    ESFEntity esfEntity = esfRecommendList.get(i);
                    if (view != null && view.getLocalVisibleRect(scrollBounds) && !esfEntity.isBrowse) {
                        esfEntity.isBrowse = true;

                        HashMap<String, String> dataMap = new HashMap<>();
                        dataMap.put("houseType", "2");
                        dataMap.put("fhId", esfEntity.houseId + "");
                        dataMap.put("ssid", TextUtils.isEmpty(DSAgent.getCommonHeaders().get("ssid")) ? ""
                                : DSAgent.getCommonHeaders().get("ssid"));
                        dataMap.put("userId", UserInfoUtil.getId(BaseApplication.getInstance()) + "");
                        dataMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
                        dataMap.put("positionId", i + "");
                        dataMap.put("uniqueKey", esfEntity.uniqueKey);
                        StatisticUtil.onSpecialEvent(StatisticUtil.A61417472, dataMap);
                    }
                }
            } else {
                if (zfRecommendList.size() == 0) {
                    return;
                }
                int index = 0;
                if (layoutManagerRecommend != null) {
                    index = layoutManagerRecommend.findLastVisibleItemPosition();
                }
                if (zfViews.size() == 0) {
                    for (int i = 0; i <= index; i++) {
                        zfViews.add(rvHouse.getChildAt(i));
                    }
                }
                for (int i = 0; i < zfViews.size(); i++) {
                    View view = zfViews.get(i);
                    ZFEntity zfEntity = zfRecommendList.get(i);
                    if (view != null && view.getLocalVisibleRect(scrollBounds) && !zfEntity.isBrowse) {
                        zfEntity.isBrowse = true;
                        HashMap<String, String> dataMap = new HashMap<>();
                        dataMap.put("houseType", "1");
                        dataMap.put("fhId", zfEntity.houseId + "");
                        dataMap.put("ssid", TextUtils.isEmpty(DSAgent.getCommonHeaders().get("ssid")) ? ""
                                : DSAgent.getCommonHeaders().get("ssid"));
                        dataMap.put("userId", UserInfoUtil.getId(BaseApplication.getInstance()) + "");
                        dataMap.put("cityCode", AppSettingUtil.getCityNo(BaseApplication.getInstance()));
                        dataMap.put("positionId", i + "");
                        dataMap.put("uniqueKey", zfEntity.uniqueKey);
                        StatisticUtil.onSpecialEvent(StatisticUtil.A07758592, dataMap);
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    /**
     * QQ
     */
    private static final int LOGINQQ = 1;
    /**
     * 微信
     */
    private static final int LOGINWX = 3;

    /**
     * 第三方登录类型 1QQ，2微博，3微信
     */
    private int tripartiteLoginType = 0;
    //QQ登录返回的用户基本信息
    private QQUserInfoEntity qqUserInfoEntity;
    //微信授权返回的用户信息
    private OnWeiXinOpenIdResult.DataBean.WeiXinUserInfo weiXinUserInfo;
    private String phoneStr;
    private String loginSucceedPublicKey;

    /**
     * 第三方登录处理
     * 第一步，发起第三方授权
     */
    private void toTripartiteLogin() {
        if (!NetWorkUtil.isNetWorkError(BaseApplication.getInstance())) {
            return;
        }
        int login = -1;
        //处理登录模式
        if (tripartiteLoginType == LOGINQQ) {//QQ
            login = SocializeType.LOGIN_QQ;
        } else if (tripartiteLoginType == LOGINWX) {//微信
            login = SocializeType.LOGIN_WX;

        }
        //发起授权
        Share.getInstance().login(getActivity(), login, new OnShareListener() {
            @Override
            public void onCancel(int shareType, @Nullable String desc) {
                CommonUtils.toast(BaseApplication.getInstance(), "取消登录", JJSToast.TOAST_DESC);
            }

            @Override
            public void onComplete(int shareType, @Nullable String desc) {
                //授权成功处理
                if (!TextUtils.isEmpty(desc)) {
                    try {
                        if (shareType == SocializeType.LOGIN_WX) {//微信
                            //第二步，微信授权成功后回返回code，通过code去获取微信的tokey和微信的用的基本信息
                            if (!TextUtils.isEmpty(desc)) {
                                getWxOpenId(desc);
                            }
                        } else if (shareType == SocializeType.LOGIN_QQ) {//QQ
                            if (!TextUtils.isEmpty(desc)) {
                                qqUserInfoEntity = JSON.parseObject(desc, QQUserInfoEntity.class);
                                if (qqUserInfoEntity != null && !TextUtils.isEmpty(qqUserInfoEntity.openID)) {
                                    //第三步，通过code获取到微信的openid，通过openid去获取手机号
                                    toOpenIdGetPhone(qqUserInfoEntity.openID);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CommonUtils.toast(BaseApplication.getInstance(), "登录失败,请用手机号登录", JJSToast.TOAST_DESC);
                    }
                }
            }

            @Override
            public void onError(int shareType, @Nullable String desc) {
                CommonUtils.toast(BaseApplication.getInstance(), "登录失败", JJSToast.TOAST_DESC);
            }
        });
    }

    /**
     * 第五步，根据授权openId去查询用户信息
     * <p>
     * 验证是否已经绑定过手机号
     *
     * @param openId 第三方账号唯一id
     */
    private void verificationIsBindingPhone(final String openId) {
        Map<String, String> stringMap = new HashMap<>();
        stringMap.put("openId", openId);
        stringMap.put("sourceType", tripartiteLoginType + "");
        Util.request(Api.QUERY_BINDING_PHONE, stringMap, new CommonResultCallback<LoginResult>(LoginResult.class) {
            @Override
            public void onResult(LoginResult response) {
                if (response != null && response.success) {
                    if (response.data == null || response.data.userInfo == null) {
                        //如果没有用户信息，就去绑定手机号，再获取用户信息
                        //去绑定手机号
                        toBindingPhone(openId);
                    } else if (response.data != null && response.data.userInfo != null) {
                        //用户信息
                        final LoginResult.LoginEntity userInfo = response.data;
                        //保存登录的公钥
                        LoginUtil.setLoginInfo(userInfo, loginSucceedPublicKey);
                        CommonUtils.toast(BaseApplication.getInstance(), "登录成功", JJSToast.TOAST_DESC);
                        LoginUtil.afterLogin(getActivity(), LoginResultManager.LOGIN_QUICK);
                        getUserInfo();
                        initToolsData();
                        //用户没头像，则用微信头像替换
                        if (weiXinUserInfo != null && TextUtils.isEmpty(response.data.userInfo.portrait)) {
                            userInfo.userInfo.portrait = weiXinUserInfo.headimgurl;
                            Map<String, String> paraMap = new HashMap();
                            paraMap.put("imageUrl", weiXinUserInfo.headimgurl);
                            updateInfo(paraMap);
                        }
//                        FinishActivityManager.getInstance().cleanTypeActivity(FinishActivityManager.LOGIN_TYPE);
                    }
                } else {
                    CommonUtils.toast(BaseApplication.getInstance(), "登录失败", JJSToast.TOAST_DESC);
                }
            }

            @Override
            public void onError(Call call, Exception e) {
            }
        });

    }

    /**
     * 第四步，如果手机号在服务端不存在，则就让用去绑定手机号
     * <p>
     * 去绑定手机号
     *
     * @param openId
     */
    private void toBindingPhone(String openId) {
        String headPic = "";
        String nickName = "";
        //姓别,1男2女
        String sex = "";
        if (tripartiteLoginType == LOGINQQ) {//QQ
            if (qqUserInfoEntity != null && qqUserInfoEntity.qqUserInfo != null) {
                if (!TextUtils.isEmpty(qqUserInfoEntity.qqUserInfo.nickname)) {
                    nickName = qqUserInfoEntity.qqUserInfo.nickname;
                }
                if (!TextUtils.isEmpty(qqUserInfoEntity.qqUserInfo.gender)) {
                    //1男 0女
                    sex = "男".equals(qqUserInfoEntity.qqUserInfo.gender) ? "1" : "2";
                }
                if (!TextUtils.isEmpty(qqUserInfoEntity.qqUserInfo.figureurl_qq_2)) {
                    headPic = qqUserInfoEntity.qqUserInfo.figureurl_qq_2;
                } else if (!TextUtils.isEmpty(qqUserInfoEntity.qqUserInfo.figureurl_qq_1)) {
                    headPic = qqUserInfoEntity.qqUserInfo.figureurl_qq_1;
                }
            }
            //去绑定手机号
            toBindingPhone(openId, headPic, nickName, sex);
        } else if (tripartiteLoginType == LOGINWX) {//WEIXIN
            if (weiXinUserInfo != null) {
                if (!TextUtils.isEmpty(weiXinUserInfo.nickname)) {
                    nickName = weiXinUserInfo.nickname;
                }
                //1男 0女
                sex = weiXinUserInfo.sex;
                if (!TextUtils.isEmpty(weiXinUserInfo.headimgurl)) {
                    headPic = weiXinUserInfo.headimgurl;
                }
            }
            //去绑定手机号
            toBindingPhone(openId, headPic, nickName, sex);
        }
    }

    //接口所需新增的微信登录参数
    private String unionId;

    /**
     * 第二步，根据微信的code获取微信的tokey和用户信息
     * <p>
     * 通过微信返回的code获取微信的openid去绑定账号
     *
     * @param code
     */
    private void getWxOpenId(String code) {
        Map<String, String> stringMap = new HashMap<>();
        stringMap.put("code", code);
        Util.request(Api.GET_WEI_XIN_OPEN_ID, stringMap, new CommonResultCallback<OnWeiXinOpenIdResult>(OnWeiXinOpenIdResult.class) {
            @Override
            public void onResult(OnWeiXinOpenIdResult response) {
                if (response != null && response.success) {
                    if (response.data != null && response.data.weixin != null && !TextUtils.isEmpty(response.data.weixin.openid)) {
                        unionId = response.data.weixin.unionid;//微信登录时用到
                        if (response.data.user != null) {
                            //获取用户基本信息
                            weiXinUserInfo = response.data.user;
                        }
                        //第三步，通过code获取到微信的openid，通过openid去获取手机号
                        //因为要用手机去获取接口加密的公钥和私钥
                        toOpenIdGetPhone(response.data.weixin.openid);
                    } else {
                        CommonUtils.toast(BaseApplication.getInstance(), "登录失败", JJSToast.TOAST_DESC);
                    }
                } else {
                    CommonUtils.toast(BaseApplication.getInstance(), "登录失败", JJSToast.TOAST_DESC);
                }
            }

            @Override
            public void onError(Call call, Exception e) {

            }
        });
    }

    /**
     * 第三步，通过code获取到微信的openid，通过openid去获取手机号
     * <p>
     * 根据第三方登录授权成功的openId获取用户手机号
     *
     * @param openId 授权的openId
     */
    private void toOpenIdGetPhone(final String openId) {
        Map<String, String> stringMap = new HashMap<>();
        stringMap.put("openId", openId);
        stringMap.put("sourceType", tripartiteLoginType + "");
        Util.request(Api.OPENID_GET_PHONE, stringMap, new CommonResultCallback<GetPhoneResult>(GetPhoneResult.class) {

            @Override
            public void onResult(GetPhoneResult response) {
                if (response != null && response.success) {
                    if (response.data != null && !TextUtils.isEmpty(response.data.mobile)) {
                        //获取手机号
                        phoneStr = response.data.mobile;
                        //第四步，如果手机号存在，则通过手机号获取公钥
                        toGetPublicKey(openId);
                    } else {
                        //第四步，如果手机号在服务端不存在，则就让用去绑定手机号
                        toBindingPhone(openId);
                    }
                } else {
                    CommonUtils.toast(BaseApplication.getInstance(), "登录失败", JJSToast.TOAST_DESC);
                }
            }

            @Override
            public void onError(Call call, Exception e) {

            }
        });
    }

    /**
     * 第四步，通过手机号获取公钥
     * <p>
     * 发送网络请求处理，获取公钥
     */
    public void toGetPublicKey(final String openid) {
        Map<String, String> params = new HashMap<>();
        params.put("mobile", phoneStr);
        Util.request(Api.KEY_PAIR, params, new CommonResultCallback<KeyPairResult>(KeyPairResult.class) {

            @Override
            public void onResult(KeyPairResult response) {
                //检查是否正常获取到公钥
                if (response.data != null && !TextUtils.isEmpty(response.data.publicKeyString)) {
                    //记录公钥
                    loginSucceedPublicKey = response.data.publicKeyString;
                    if (tripartiteLoginType == LOGINQQ) {//QQ
                        //如果QQ用户信息存在
                        if (qqUserInfoEntity != null && !TextUtils.isEmpty(qqUserInfoEntity.openID)) {
                            //第五步，根据授权openId去查询用户信息
                            verificationIsBindingPhone(qqUserInfoEntity.openID);
                        }
                    } else if (tripartiteLoginType == LOGINWX) {//微信
                        if (!TextUtils.isEmpty(openid)) {
                            //第五步，根据授权openId去查询用户信息
                            verificationIsBindingPhone(openid);
                        }
                    }
                } else {
                    LoadDataDialog.closeDialog();
                    CommonUtils.toast(BaseApplication.getInstance(), "登录失败", JJSToast.TOAST_DESC);
                    Consts.ISLOGIN = false;
                }
            }

            @Override
            public void onError(Call call, Exception e) {
                LoadDataDialog.closeDialog();
                CommonUtils.toast(BaseApplication.getInstance(), "登录失败", JJSToast.TOAST_DESC);
                Consts.ISLOGIN = false;
            }
        });
    }


    /**
     * 绑定手机号
     *
     * @param openId
     * @param headPic
     * @param nickName
     * @param sex
     */
    private void toBindingPhone(String openId, String headPic, String nickName, String sex) {
        Bundle intent = new Bundle();
        intent.putInt("showType", 1);
        intent.putString("openId", openId);
        intent.putInt("loginType", tripartiteLoginType);
        intent.putString("headPic", headPic);
        intent.putString("nickName", nickName);
        intent.putString("sex", sex);
        if (!TextUtils.isEmpty(unionId)) {
            intent.putString("unionId", unionId);
        }
        IntentUtil.gotoActivity(getActivity(), VerificationCodeActivity.class, intent);
    }

    /**
     * 登录成功后都去刷新乐乐券
     */
    private void updateLeLeQuan() {
        //登录成功都去调注册领券接口
        CommonUtils.registerGetLeLeQuan(new CommonUtils.OnRequestCallBack() {
            @Override
            public void onResult(String result) {
                if (getActivity() != null && !getActivity().isFinishing()) {
                    if (com.jjshome.common.utils.TextUtil.isValidate(result)) {
                        Result response = JSON.parseObject(result, Result.class);
                        if (response != null && response.success) {
                            int count = 0;
                            if (response.data != null) {
                                count = response.data.getInteger("value");
                            }
                            showLeLeJuanDzDialog(count);
                        } else {
                            CommonUtils.toastWithIcon(getActivity(),
                                    response != null && com.jjshome.common.utils.TextUtil.isValidate(response.errorMsg) ? response.errorMsg : "领取超时，请重新领取",
                                    com.leyoujia.lyj.searchhouse.R.mipmap.icon_toast_gl);
                        }
                    } else {
                        CommonUtils.toastWithIcon(getActivity(), "领取超时，请重新领取", com.leyoujia.lyj.searchhouse.R.mipmap.icon_toast_gl);
                    }
                }
            }

            @Override
            public void onError(Call call, Exception e) {
                if (getActivity() != null && !getActivity().isFinishing()) {
                    CommonUtils.toastWithIcon(getActivity(), "领取超时，请重新领取", com.leyoujia.lyj.searchhouse.R.mipmap.icon_toast_gl);
                }
            }
        });
    }

    /**
     * 乐乐劵到账
     */
    private void showLeLeJuanDzDialog(int count) {
        final Dialog dialog = new Dialog(getActivity(), com.jjshome.common.R.style.AlertDialogStyle);
        View view = LayoutInflater.from(getActivity()).inflate(com.leyoujia.lyj.searchhouse.R.layout.dialog_lelejuan_tip_dz, null);
        dialog.addContentView(view, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        dialog.setContentView(view);
        TextView tvLeLeJuan = view.findViewById(com.leyoujia.lyj.searchhouse.R.id.tv_lelejuan);
        TextView tvLeLeJuanTip = view.findViewById(com.leyoujia.lyj.searchhouse.R.id.tv_lelejuan_tip);
        if (count > 0) {
            tvLeLeJuan.setText(String.valueOf(count));
            tvLeLeJuanTip.setText(String.format("%d元乐乐券已到账", count));
        } else {
            tvLeLeJuan.setText("1200");
            tvLeLeJuanTip.setText("1200元乐乐券已到账");
        }
        ImageView ivClose = view.findViewById(com.leyoujia.lyj.searchhouse.R.id.iv_lelejuan_close);
        ivClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        StatisticUtil.initDialog(dialog);
        dialog.show();
    }

    /**
     * 更新用户信息
     */
    private void updateInfo(Map params) {
        params = VerifyUtil.getKeyMap(BaseApplication.getInstance(), params);
        Util.request(Api.UPDATE_USER_INFO, params, new CommonResultCallback<Result>(Result.class) {

            @Override
            public void onResult(Result response) {
            }

            @Override
            public void onError(Call call, Exception e) {
            }
        });
    }
}
