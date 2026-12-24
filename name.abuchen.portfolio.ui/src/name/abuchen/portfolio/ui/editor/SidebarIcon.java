package name.abuchen.portfolio.ui.editor;

import org.eclipse.swt.SWT;
import org.eclipse.swt.graphics.GC;

import name.abuchen.portfolio.model.Watchlist;
import name.abuchen.portfolio.ui.views.AccountListView;
import name.abuchen.portfolio.ui.views.AllTransactionsView;
import name.abuchen.portfolio.ui.views.GroupedAccountsListView;
import name.abuchen.portfolio.ui.views.InvestmentPlanListView;
import name.abuchen.portfolio.ui.views.PerformanceChartView;
import name.abuchen.portfolio.ui.views.PerformanceView;
import name.abuchen.portfolio.ui.views.PortfolioListView;
import name.abuchen.portfolio.ui.views.ReturnsVolatilityChartView;
import name.abuchen.portfolio.ui.views.SecuritiesPerformanceView;
import name.abuchen.portfolio.ui.views.SecurityListView;
import name.abuchen.portfolio.ui.views.SecurityPriceUpdateView;
import name.abuchen.portfolio.ui.views.StatementOfAssetsHistoryView;
import name.abuchen.portfolio.ui.views.StatementOfAssetsView;
import name.abuchen.portfolio.ui.views.currency.CurrencyView;
import name.abuchen.portfolio.ui.views.dashboard.DashboardView;
import name.abuchen.portfolio.ui.views.holdings.HoldingsPieChartView;
import name.abuchen.portfolio.ui.views.payments.PaymentsView;
import name.abuchen.portfolio.ui.views.settings.SettingsView;
import name.abuchen.portfolio.ui.views.taxonomy.TaxonomyView;
import name.abuchen.portfolio.ui.views.trades.TradeDetailsView;

enum SidebarIcon
{
    SECURITIES, WATCHLIST, DEPOSITS, PORTFOLIO, GROUPED, PLAN, TRANSACTIONS, ASSETS, CHART, HOLDINGS, DASHBOARD,
    CALCULATION, VOLATILITY, PAYMENTS, TRADES, TAXONOMY, CURRENCY, SETTINGS, UPDATE, GENERIC, ADD;

    static final int SIZE = 16;

    static SidebarIcon forItem(Navigation.Item item)
    {
        var view = item.getViewClass();
        if (view == null)
            return null;

        if (item.getParameter() instanceof Watchlist)
            return WATCHLIST;
        if (view == SecurityListView.class || view == SecuritiesPerformanceView.class)
            return SECURITIES;
        if (view == AccountListView.class)
            return DEPOSITS;
        if (view == PortfolioListView.class)
            return PORTFOLIO;
        if (view == GroupedAccountsListView.class)
            return GROUPED;
        if (view == InvestmentPlanListView.class)
            return PLAN;
        if (view == AllTransactionsView.class)
            return TRANSACTIONS;
        if (view == StatementOfAssetsView.class)
            return ASSETS;
        if (view == StatementOfAssetsHistoryView.class || view == PerformanceChartView.class)
            return CHART;
        if (view == HoldingsPieChartView.class)
            return HOLDINGS;
        if (view == DashboardView.class)
            return DASHBOARD;
        if (view == PerformanceView.class)
            return CALCULATION;
        if (view == ReturnsVolatilityChartView.class)
            return VOLATILITY;
        if (view == PaymentsView.class)
            return PAYMENTS;
        if (view == TradeDetailsView.class)
            return TRADES;
        if (view == TaxonomyView.class)
            return TAXONOMY;
        if (view == CurrencyView.class)
            return CURRENCY;
        if (view == SettingsView.class)
            return SETTINGS;
        if (view == SecurityPriceUpdateView.class)
            return UPDATE;

        return GENERIC;
    }

    void draw(GC gc, int x, int y)
    {
        var antialias = gc.getAntialias();
        var lineWidth = gc.getLineWidth();
        gc.setAntialias(SWT.ON);
        gc.setLineWidth(1);

        try
        {
            switch (this)
            {
                case SECURITIES -> {
                    poly(gc, x, y, 2, 1, 10, 1, 14, 5, 14, 14, 2, 14, 2, 1);
                    poly(gc, x, y, 10, 1, 10, 5, 14, 5);
                    poly(gc, x, y, 5, 11, 8, 8, 10, 10, 12, 7);
                }
                case WATCHLIST -> {
                    rect(gc, x, y, 2, 2, 11, 11);
                    poly(gc, x, y, 5, 5, 10, 5);
                    poly(gc, x, y, 5, 8, 10, 8);
                    poly(gc, x, y, 5, 11, 8, 11);
                }
                case DEPOSITS -> {
                    poly(gc, x, y, 1, 5, 8, 1, 15, 5, 1, 5);
                    poly(gc, x, y, 3, 6, 3, 12);
                    poly(gc, x, y, 8, 6, 8, 12);
                    poly(gc, x, y, 13, 6, 13, 12);
                    poly(gc, x, y, 1, 13, 15, 13);
                }
                case PORTFOLIO -> {
                    rect(gc, x, y, 1, 5, 13, 9);
                    poly(gc, x, y, 5, 5, 5, 2, 10, 2, 10, 5);
                    poly(gc, x, y, 1, 9, 14, 9);
                    rect(gc, x, y, 7, 8, 2, 2);
                }
                case GROUPED -> {
                    poly(gc, x, y, 1, 5, 8, 1, 15, 5, 8, 9, 1, 5);
                    poly(gc, x, y, 1, 8, 8, 12, 15, 8);
                    poly(gc, x, y, 1, 11, 8, 15, 15, 11);
                }
                case PLAN -> {
                    rect(gc, x, y, 2, 3, 11, 11);
                    poly(gc, x, y, 2, 6, 13, 6);
                    poly(gc, x, y, 5, 1, 5, 4);
                    poly(gc, x, y, 10, 1, 10, 4);
                    poly(gc, x, y, 5, 10, 7, 12, 11, 8);
                }
                case TRANSACTIONS -> {
                    poly(gc, x, y, 1, 5, 14, 5, 11, 2);
                    poly(gc, x, y, 14, 5, 11, 8);
                    poly(gc, x, y, 14, 11, 1, 11, 4, 8);
                    poly(gc, x, y, 1, 11, 4, 14);
                }
                case ASSETS -> {
                    rect(gc, x, y, 2, 2, 11, 12);
                    poly(gc, x, y, 5, 5, 10, 5);
                    rect(gc, x, y, 5, 8, 2, 3);
                    rect(gc, x, y, 9, 7, 2, 4);
                }
                case CHART -> {
                    poly(gc, x, y, 2, 2, 2, 13, 14, 13);
                    poly(gc, x, y, 4, 10, 7, 6, 10, 8, 14, 3);
                }
                case HOLDINGS -> {
                    gc.drawArc(x + 1, y + 3, 11, 11, 90, 270);
                    poly(gc, x, y, 6, 3, 6, 8, 12, 8);
                    gc.drawArc(x + 4, y, 10, 10, 0, 90);
                    poly(gc, x, y, 9, 0, 9, 5, 14, 5);
                }
                case DASHBOARD -> {
                    rect(gc, x, y, 2, 2, 5, 5);
                    rect(gc, x, y, 9, 2, 5, 5);
                    rect(gc, x, y, 2, 9, 5, 5);
                    rect(gc, x, y, 9, 9, 5, 5);
                }
                case CALCULATION -> {
                    rect(gc, x, y, 3, 1, 10, 13);
                    rect(gc, x, y, 5, 3, 6, 3);
                    poly(gc, x, y, 5, 9, 7, 9);
                    poly(gc, x, y, 9, 9, 11, 9);
                    poly(gc, x, y, 5, 12, 7, 12);
                    poly(gc, x, y, 9, 12, 11, 12);
                }
                case VOLATILITY -> {
                    poly(gc, x, y, 2, 2, 2, 13, 14, 13);
                    oval(gc, x, y, 4, 8, 2, 2);
                    oval(gc, x, y, 7, 5, 2, 2);
                    oval(gc, x, y, 11, 3, 2, 2);
                    oval(gc, x, y, 10, 9, 2, 2);
                }
                case PAYMENTS -> {
                    rect(gc, x, y, 1, 4, 13, 8);
                    oval(gc, x, y, 5, 6, 5, 4);
                    poly(gc, x, y, 3, 7, 3, 9);
                    poly(gc, x, y, 12, 7, 12, 9);
                }
                case TRADES -> {
                    poly(gc, x, y, 4, 13, 4, 2, 1, 5);
                    poly(gc, x, y, 4, 2, 7, 5);
                    poly(gc, x, y, 11, 2, 11, 13, 8, 10);
                    poly(gc, x, y, 11, 13, 14, 10);
                }
                case TAXONOMY -> {
                    rect(gc, x, y, 6, 1, 4, 4);
                    poly(gc, x, y, 8, 5, 8, 8, 3, 8, 3, 10);
                    poly(gc, x, y, 8, 8, 13, 8, 13, 10);
                    rect(gc, x, y, 1, 10, 4, 4);
                    rect(gc, x, y, 11, 10, 4, 4);
                }
                case CURRENCY -> {
                    oval(gc, x, y, 1, 1, 13, 13);
                    gc.drawArc(x + 5, y + 4, 6, 8, 45, 270);
                    poly(gc, x, y, 4, 7, 10, 7);
                    poly(gc, x, y, 4, 9, 9, 9);
                }
                case SETTINGS -> {
                    poly(gc, x, y, 2, 4, 5, 4);
                    oval(gc, x, y, 5, 2, 4, 4);
                    poly(gc, x, y, 9, 4, 14, 4);
                    poly(gc, x, y, 2, 12, 8, 12);
                    oval(gc, x, y, 8, 10, 4, 4);
                    poly(gc, x, y, 12, 12, 14, 12);
                }
                case UPDATE -> {
                    gc.drawArc(x + 2, y + 2, 11, 11, 35, 285);
                    poly(gc, x, y, 14, 2, 14, 7, 9, 7);
                }
                case GENERIC -> {
                    rect(gc, x, y, 3, 2, 10, 12);
                    poly(gc, x, y, 5, 5, 11, 5);
                    poly(gc, x, y, 5, 8, 11, 8);
                    poly(gc, x, y, 5, 11, 9, 11);
                }
                case ADD -> {
                    oval(gc, x, y, 1, 1, 13, 13);
                    poly(gc, x, y, 4, 7, 11, 7);
                    poly(gc, x, y, 7, 4, 7, 11);
                }
            }
        }
        finally
        {
            gc.setLineWidth(lineWidth);
            gc.setAntialias(antialias);
        }
    }

    private static void rect(GC gc, int x, int y, int dx, int dy, int width, int height)
    {
        gc.drawRectangle(x + dx, y + dy, width, height);
    }

    private static void oval(GC gc, int x, int y, int dx, int dy, int width, int height)
    {
        gc.drawOval(x + dx, y + dy, width, height);
    }

    private static void poly(GC gc, int x, int y, int... points)
    {
        for (int i = 0; i < points.length; i += 2)
        {
            points[i] += x;
            points[i + 1] += y;
        }
        gc.drawPolyline(points);
    }
}
