package com.example.demo2playresfrom2cellphonest;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;

public class BoardGame extends View {

    private int startX;
    private int startY;
    private  int endX;
    private int endY;
    private Context context;
    private FbModule fbModule;
    Paint p,p2;
    private Position position = null;


    public BoardGame(Context context) {
        super(context);

        fbModule = new FbModule(getContext());
        fbModule.setPositionInFirebase(null);
        p = new Paint();
        p.setStrokeWidth(30);
        p2 = new Paint();
        p2.setStrokeWidth(20);
        p2.setColor(Color.RED);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        canvas.drawLine(startX,startY,endX,endY,p);
        if(position != null)
            canvas.drawLine(position.getStartX(), position.getStartY(), position.getEndX(), position.getEndY(), p2);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        int x = (int) event.getX();
        int y = (int) event.getY();

        if(event.getAction() == MotionEvent.ACTION_DOWN)
        {
            startX = x;
            startY = y;
            endX = x;
            endY = y;
            invalidate();
        }

        if(event.getAction() == MotionEvent.ACTION_MOVE)
        {
            endX = x;
            endY = y;
            invalidate();
        }

        if(event.getAction() == MotionEvent.ACTION_UP)
        {
            endX = x;
            endY = y;
            Position position = new Position(startX,startY,endX,endY);
            startX = startY = endX = endY = -1;

            fbModule.setPositionInFirebase(position);
            //invalidate();
        }

        return true;
    }

    public void setPositionFromFb(Position position) {
        this.position = position;
        invalidate();
    }
}
