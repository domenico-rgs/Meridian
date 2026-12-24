package name.abuchen.portfolio.ui;

import java.net.URL;

import org.eclipse.core.runtime.FileLocator;
import org.eclipse.core.runtime.IPath;
import org.eclipse.core.runtime.Path;
import org.eclipse.core.runtime.Platform;
import org.eclipse.jface.resource.ImageDescriptor;
import org.eclipse.jface.resource.ImageRegistry;
import org.eclipse.swt.graphics.Image;
import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;

import name.abuchen.portfolio.model.ImageManager;

@SuppressWarnings("restriction")
public enum Images
{
    // logos

    LOGO_16("pp_16.png"), //$NON-NLS-1$
    LOGO_32("pp_32.png"), //$NON-NLS-1$
    LOGO_48("pp_48.png"), //$NON-NLS-1$
    LOGO_128("pp_128.png"), //$NON-NLS-1$
    LOGO_256("pp_256.png"), //$NON-NLS-1$
    LOGO_512("pp_512.png"), //$NON-NLS-1$

    // UX elements

    BANNER("banner.png"), //$NON-NLS-1$
    HANDLE_NS("handle_ns.png"), //$NON-NLS-1$
    HANDLE_WE("handle_we.png"), //$NON-NLS-1$

    // model items

    SECURITY("meridian/security.svg"), //$NON-NLS-1$
    SECURITY_RETIRED("meridian/security_retired.svg"), //$NON-NLS-1$
    ACCOUNT("meridian/account.svg"), //$NON-NLS-1$
    PORTFOLIO("meridian/portfolio.svg"), //$NON-NLS-1$
    GROUPEDACCOUNTS("meridian/groupedaccounts.svg"), //$NON-NLS-1$
    GROUPEDACCOUNTS_ON("meridian/groupedaccounts_on.svg"), //$NON-NLS-1$
    WATCHLIST("meridian/watchlist.svg"), //$NON-NLS-1$
    INVESTMENTPLAN("meridian/investmentplan.svg"), //$NON-NLS-1$
    NOTE("meridian/note.svg"), //$NON-NLS-1$
    BOOKMARK("meridian/bookmark.svg"), //$NON-NLS-1$
    BOOKMARK_OPEN("meridian/bookmark_open.svg"), //$NON-NLS-1$

    // tool bar

    PLUS("meridian/plus.svg"), //$NON-NLS-1$
    CONFIG("meridian/config.svg"), //$NON-NLS-1$
    EXPORT("meridian/export.svg"), //$NON-NLS-1$
    SAVE("meridian/save.svg"), //$NON-NLS-1$
    FILTER_ON("meridian/filter_on.svg"), //$NON-NLS-1$
    FILTER_OFF("meridian/filter_off.svg"), //$NON-NLS-1$
    CALENDAR_ON("meridian/calendar_on.svg"), //$NON-NLS-1$
    CALENDAR_OFF("meridian/calendar_off.svg"), //$NON-NLS-1$
    CLOCK("meridian/clock.svg"), //$NON-NLS-1$
    MEASUREMENT_ON("meridian/measurement_on.svg"), //$NON-NLS-1$
    MEASUREMENT_OFF("meridian/measurement_off.svg"), //$NON-NLS-1$
    CROSSHAIR_ON("meridian/crosshair_on.svg"), //$NON-NLS-1$
    CROSSHAIR_OFF("meridian/crosshair_off.svg"), //$NON-NLS-1$

    // views

    VIEW_TABLE("meridian/view_table.svg"), //$NON-NLS-1$
    VIEW_TREEMAP("meridian/view_treemap.svg"), //$NON-NLS-1$
    VIEW_PIECHART("meridian/view_piechart.svg"), //$NON-NLS-1$
    VIEW_DONUT("meridian/view_donut.svg"), //$NON-NLS-1$
    VIEW_REBALANCING("meridian/view_rebalancing.svg"), //$NON-NLS-1$
    VIEW_STACKEDCHART("meridian/view_stackedchart.svg"), //$NON-NLS-1$
    VIEW_STACKEDCHART_ACTUALVALUE("meridian/view_stackedchart_actualvalue.svg"), //$NON-NLS-1$
    VIEW_BARCHART("meridian/view_barchart.svg"), //$NON-NLS-1$
    VIEW_LINECHART("meridian/view_linechart.svg"), //$NON-NLS-1$

    CHECK("meridian/check.svg"), //$NON-NLS-1$
    EDIT("meridian/edit.svg"), //$NON-NLS-1$
    XMARK("meridian/xmark.svg"), //$NON-NLS-1$
    QUICKFIX("meridian/quickfix.svg"), //$NON-NLS-1$
    ADD("meridian/add.svg"), //$NON-NLS-1$
    REMOVE("meridian/remove.svg"), //$NON-NLS-1$
    TRASH("meridian/trash.svg"), //$NON-NLS-1$
    NEXT("meridian/next.svg"), //$NON-NLS-1$
    PREVIOUS("meridian/previous.svg"), //$NON-NLS-1$
    CHEVRON("meridian/chevron.svg"), //$NON-NLS-1$
    DOT_HORIZONAL("meridian/dot_horizonal.svg"), //$NON-NLS-1$
    INTERVAL("meridian/interval.svg"), //$NON-NLS-1$
    NEW_TRANSACTION("meridian/new_transaction.svg"), //$NON-NLS-1$
    INVERT_EXCHANGE_RATE("meridian/invert_exchange_rate.svg"), //$NON-NLS-1$
    IMPORT_FILE("meridian/import_file.svg"), //$NON-NLS-1$
    EXPORT_FILE("meridian/export_file.svg"), //$NON-NLS-1$

    CATEGORY("meridian/category.svg"), //$NON-NLS-1$
    UNASSIGNED_CATEGORY("meridian/unassigned_category.svg"), //$NON-NLS-1$

    VIEW("meridian/view.svg"), //$NON-NLS-1$
    VIEW_SELECTED("meridian/view_selected.svg"), //$NON-NLS-1$
    VIEW_PLUS("meridian/view_plus.svg"), //$NON-NLS-1$
    VIEW_SHARE("meridian/view_share.svg"), //$NON-NLS-1$

    TEXT("meridian/text.svg"), //$NON-NLS-1$

    OK("meridian/ok.svg"), //$NON-NLS-1$
    ERROR("meridian/error.svg"), //$NON-NLS-1$
    WARNING("meridian/warning.svg"), //$NON-NLS-1$
    INFO("meridian/info.svg"), //$NON-NLS-1$
    ONLINE("meridian/online.svg"), //$NON-NLS-1$
    ERROR_NOTICE("meridian/error_notice.svg"), //$NON-NLS-1$

    VISIBLE("meridian/visible.svg"), //$NON-NLS-1$
    HIDDEN("meridian/hidden.svg"), //$NON-NLS-1$

    CIRCLE_CHECK("meridian/circle_check.svg"), //$NON-NLS-1$
    CIRCLE_SLASH("meridian/circle_slash.svg"), //$NON-NLS-1$
    CIRCLE_X_MARK("meridian/circle_x_mark.svg"), //$NON-NLS-1$
    CIRCLE_CHECK_FILLED("meridian/circle_check_filled.svg"), //$NON-NLS-1$
    CIRCLE_SLASH_FILLED("meridian/circle_slash_filled.svg"), //$NON-NLS-1$
    CIRCLE_X_MARK_FILLED("meridian/circle_x_mark_filled.svg"), //$NON-NLS-1$

    // 3rd party logos

    POEDITOR_LOGO("poeditor-logo.png"), //$NON-NLS-1$
    DIVVYDIARY_LOGO("logos/divvydiary.svg"), //$NON-NLS-1$
    MYDIVIDENDS24_LOGO("mydividends24.de-logo.png"), //$NON-NLS-1$
    EODHISTORICALDATA_LOGO("eodhistoricaldata-logo.png"), //$NON-NLS-1$
    PORTFOLIO_REPORT_LOGO("portfolio-report.net-logo.png"), //$NON-NLS-1$
    GITHUB_LOGO("github.com-logo.png"); //$NON-NLS-1$

    static
    {
        // Enable use of HiDPI icons as described here:
        // https://bugs.eclipse.org/bugs/show_bug.cgi?id=459412#c8
        // But: for now it needs enabling via JFace debug option, which in turn
        // are only set when using the non-e4 org.eclipse.ui bundle. Alas, we
        // enable it directly.

        // On Mac OS X and Windows it works for me, on Linux the wrong images
        // got loaded. Therefore I do not activate it for Linux
        if (!Platform.OS_LINUX.equals(Platform.getOS()))
            org.eclipse.jface.internal.InternalPolicy.DEBUG_LOAD_URL_IMAGE_DESCRIPTOR_2x = true;
    }

    private static ImageRegistry imageRegistry = new ImageRegistry();

    private final String file;

    private Images(String file)
    {
        this.file = file;
    }

    public static Image resolve(String file, boolean disabled)
    {
        String key = file + ":" + disabled; //$NON-NLS-1$
        Image image = imageRegistry.get(key);
        if (image != null)
            return image;

        descriptor(file); // lazy loading
        image = imageRegistry.get(file);

        if (disabled)
        {
            image = ImageManager.getDisabledVersion(image);
            imageRegistry.put(key, image); // $NON-NLS-1$
        }

        return image;
    }

    public static Image resolveWithAlpha(String file, int alpha)
    {
        String key = file + ":alpha:" + alpha; //$NON-NLS-1$
        Image image = imageRegistry.get(key);
        if (image != null)
            return image;

        image = ImageManager.getAlphaVersion(resolve(file, false), alpha);
        imageRegistry.put(key, image);
        return image;
    }

    private static ImageDescriptor descriptor(String file)
    {
        ImageDescriptor descriptor = imageRegistry.getDescriptor(file);
        if (descriptor == null)
        {
            Bundle bundle = FrameworkUtil.getBundle(Images.class);
            IPath path = new Path("icons/" + file); //$NON-NLS-1$
            URL url = FileLocator.find(bundle, path, null);
            descriptor = ImageDescriptor.createFromURL(url);
            imageRegistry.put(file, descriptor);
        }
        return descriptor;
    }

    public ImageDescriptor descriptor()
    {
        return descriptor(file);
    }

    public Image image()
    {
        return resolve(file, false);
    }

    public Image image(boolean disabled)
    {
        return resolve(file, disabled);
    }

    public Image imageWithAlpha(int alpha)
    {
        return resolveWithAlpha(file, alpha);
    }

    public String getImageURI()
    {
        return "platform:/plugin/" + PortfolioPlugin.PLUGIN_ID + "/icons/" + file; //$NON-NLS-1$ //$NON-NLS-2$
    }
}
