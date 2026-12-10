package com.flyjingfish.openimagefulllib;

import android.content.Context;
import android.util.AttributeSet;

import com.flyjingfish.openimagelib.utils.ScreenUtils;


public class StandardOpenImageVideoPlayer2 extends OpenImageCoverVideoPlayer {

    public StandardOpenImageVideoPlayer2(Context context) {
        super(context);
    }

    public StandardOpenImageVideoPlayer2(Context context, AttributeSet attrs) {
        super(context, attrs);
        if (mTopContainer != null){
            mTopContainer.setPadding(0, ScreenUtils.getStatusBarHeight(context)+mTopContainer.getPaddingTop(), 0, 0);
        }
        changeUiToNormal();
    }

    @Override
    public int getLayoutId() {
        return R.layout.open_image_layout_videos2;
    }

    public void startViewChange(int visible) {
        findViewById(R.id.start).setVisibility(visible);
    }

    @Override
    protected void touchSurfaceMoveFullLogic(float absDeltaX, float absDeltaY) {
        super.touchSurfaceMoveFullLogic(absDeltaX, absDeltaY);
        //不给触摸快进，如果需要，屏蔽下方代码即可
        mChangePosition = false;

        //不给触摸音量，如果需要，屏蔽下方代码即可
        mChangeVolume = false;

        //不给触摸亮度，如果需要，屏蔽下方代码即可
        mBrightness = false;
    }
}
