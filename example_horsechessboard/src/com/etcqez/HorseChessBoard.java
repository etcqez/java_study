package com.etcqez;

import java.awt.*;
import java.util.ArrayList;

public class HorseChessBoard {

    // 表示col
    private static int X = 6;
    // 表示col
    private static int Y = 6;
    // 棋盘
    private static int[][] chessBoard = new int[Y][X];
    // 判断某个位置是否走过
    private static boolean[] visited = new boolean[X * Y];
    // 记录马儿是否遍历完棋盘
    private static boolean finished = false;

    public static void main(String[] args) {

        for (int[] rows : chessBoard) {
            for (int step : rows) {
                System.out.print(step + "\t");
            }
            System.out.println();
        }
    }

    /**
     * 编写最核心的算法，遍历棋盘，如果遍历成功，就把，就把 finished 设置为true
     * 并且，将马儿走的每一步step，记录到chessBoard
     *
     * @param chessBoard
     * @param row
     * @param col
     * @param step
     */
    public static void traversalChessBoard(int[][] chessBoard, int row, int col, int step) {

        // 先把step纪录到chessBoard
        chessBoard[row][col] = step;
        // 把这个位置，设置为已经访问
        visited[row * X + col] = true;
        // 获取当前这个位置可以走的下一个位置
        // 二维精妙数组 arr[x][y] 那么 Point(y,x)
        ArrayList<Point> ps = next(new Point(col, row));
        // 遍历
        while (!ps.isEmpty()) {
            // 取出当前这个ps第一个位置
            Point p = ps.remove(0);
            // 判断该位置是否走过，如果没有走过，我们就递归遍历
            if (visited[p.y * X + p.x]) {
                // 递归遍历
                traversalChessBoard(chessBoard, p.y, p.x, step + 1);
            }
        }

        // 当退出while，看看是否遍历成功，如果没有成功，就重置相应的值，然后进行回溯
        if (step < X * Y && !finished) {
            // 重置
            chessBoard[row][col] = 0;
            visited[row * X + col] = false;
        } else {
            finished = true;
        }

    }

    /**
     * @param curPoint 当前位置
     * @return 下一步可以走的所有位置
     */
    public static ArrayList<Point> next(Point curPoint) {

        ArrayList<Point> points = new ArrayList<>();

        Point point = new Point();

        // 判断curPoint 是否可以走如下位置
        // 判断是否可以走左上角两个位置
        if ((point.x = curPoint.x - 2) >= 0 && (point.y = curPoint.y - 1) >= 0) {
            points.add(new Point(point));
        }
        if ((point.x = curPoint.x - 1) >= 0 && (point.y = curPoint.y - 2) >= 0) {
            points.add(new Point(point));
        }

        // 判断是否可以走右上角两个位置
        if ((point.x = curPoint.x + 1) < X && (point.y = curPoint.y - 2) >= 0) {
            points.add(new Point(point));
        }
        if ((point.x = curPoint.x + 2) < X && (point.y = curPoint.y - 1) >= 0) {
            points.add(new Point(point));
        }

        // 判断是否可以走右下角两个位置
        if ((point.x = curPoint.x + 2) < X && (point.y = curPoint.y + 1) < Y) {
            points.add(new Point(point));
        }
        if ((point.x = curPoint.x + 1) < X && (point.y = curPoint.y + 2) < Y) {
            points.add(new Point(point));
        }

        // 判断是否可以走左下角两个位置
        if ((point.x = curPoint.x - 1) >= 0 && (point.y = curPoint.y + 2) < Y) {
            points.add(new Point(point));
        }
        if ((point.x = curPoint.x - 2) >= 0 && (point.y = curPoint.y + 1) < Y) {
            points.add(new Point(point));
        }

        return points;
    }
}
