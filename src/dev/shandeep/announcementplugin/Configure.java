package dev.shandeep.announcementplugin;

import sailpoint.rest.plugin.AllowAll;
import sailpoint.rest.plugin.BasePluginResource;
import sailpoint.tools.GeneralException;

import java.util.Map;
import java.util.HashMap;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;

/**
 * The REST resource for generating the announcement text from settings.
 * Version - 3.2
 * Supported IdentityIQ - 9.0 (Tomcat 10 / 11)
 * @author Shandeep Srinivas <https://shandeep.dev>
 */
@Path("AnnouncementPlugin")
@Produces("application/json")
@Consumes("application/json")
public class Configure extends BasePluginResource {
	
    private static final Map<String, String> animationClassMap = new HashMap<String, String>();

    static {
        animationClassMap.put("No Animation", "announcementNoAnimation");
        animationClassMap.put("Right To Left", "announcementRightToLeft");
        animationClassMap.put("Left To Right", "announcementLeftToRight");
        animationClassMap.put("Top To Bottom", "announcementTopToBottom");
        animationClassMap.put("Bottom To Top", "announcementBottomToTop");
        animationClassMap.put("Bounce", "announcementBounce");
    }

    @Override
    public String getPluginName() {
        return "Announcement";
    }

    /**
     * Gets Announcement text from settings.
     *
     * @return The String containing the announcement.
     * @throws GeneralException
     */
    @GET
    @Path("configure")
    @AllowAll
    public String Configure() throws GeneralException {
        String announcement = getSettingString("announcement");
        String cssContent = getSettingString("cssContent");
        boolean showInHome = getSettingBool("showInHome");
        String animation = getSettingString("animation");
        boolean fading = getSettingBool("fading");
        boolean pause = getSettingBool("pause");
        String result = null;
        if(showInHome) {
            //result = "<marquee style='" + cssContent + "'>" + announcement + "</marquee>";
            String animationClassName = animationClassMap.get(animation);
            result = "<div class=\"" + animationClassName + (fading ? " announcementFade" : "") + (pause ? " announcementPauseOnHover" : "")  + "\" style=\"" + cssContent + "\"><p>" + announcement + "</p></div>";
        }
        return result;
    }

}

