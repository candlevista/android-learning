package com.example.androiddemo.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.androiddemo.R;

public class HouseSectionView extends LinearLayout implements View.OnClickListener {

    private Context mContext;
    private HouseSectionViewListener mListener;

    public HouseSectionView(Context context) {
        super(context);
        init(context);
    }

    public HouseSectionView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public HouseSectionView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        mContext = context;
        LayoutInflater inflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        LinearLayout root = (LinearLayout) inflater.inflate(R.layout.view_house_section, this, true);

        TextView area = root.findViewById(R.id.tv_filter_area);
        TextView price = root.findViewById(R.id.tv_filter_price);
        TextView door = root.findViewById(R.id.tv_filter_door);
        TextView more = root.findViewById(R.id.tv_filter_more);
        TextView sort = root.findViewById(R.id.tv_filter_sort);

        area.setOnClickListener(this);
        price.setOnClickListener(this);
        door.setOnClickListener(this);
        more.setOnClickListener(this);
        sort.setOnClickListener(this);
    }

    public void setListener(HouseSectionViewListener listener) {
        mListener = listener;
    }

    public interface HouseSectionViewListener {
        enum FilterType {
            Area,
            Price,
            Door,
            More,
            Sort,
        }

        void onClickFilter(FilterType type);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tv_filter_area: {
                mListener.onClickFilter(HouseSectionViewListener.FilterType.Area);
            }
            break;
            case R.id.tv_filter_price: {
                mListener.onClickFilter(HouseSectionViewListener.FilterType.Price);
            }
            break;
            case R.id.tv_filter_door: {
                mListener.onClickFilter(HouseSectionViewListener.FilterType.Door);
            }
            break;
            case R.id.tv_filter_more: {
                mListener.onClickFilter(HouseSectionViewListener.FilterType.More);
            }
            break;
            case R.id.tv_filter_sort: {
                mListener.onClickFilter(HouseSectionViewListener.FilterType.Sort);
            }
            break;
            default:
                break;
        }
    }
}
