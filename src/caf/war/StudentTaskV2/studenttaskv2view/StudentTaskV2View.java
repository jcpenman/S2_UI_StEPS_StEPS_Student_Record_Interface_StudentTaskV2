/**
 * 
 */
package caf.war.StudentTaskV2.studenttaskv2view;

/**
 * @author BSU-User
 *
 */

import javax.portlet.PortletPreferences;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "StudentTaskV2View")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentTaskV2View", beanType = BeanType.PORTLET)
public class StudentTaskV2View  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private transient caf.war.StudentTaskV2.StudentTaskV2 studentTaskV2 = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"taskID", "cancelUrl", "finishUrl", "HeaderTitle", "showDebug", "stud_ref_no", "stud_crse_year_id", "editMode", "renderPortlet", "taskAction", "inactiveTime", "clearQue"
	};
	private transient caf.war.StudentTaskV2.studenttaskv2relatedtasksview.StudentTaskV2RelatedTasksViewDefaultviewView studentTaskV2RelatedTasksViewDefaultviewView = null;
	private static final String[][] STUDENTTASKV2RELATEDTASKSVIEWDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] {
	};
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public StudentTaskV2View() {
		super(PREFERENCES_NAMES);
	}
	
	/**
	 * Call this method in order to persist
	 * Portlet preferences
	 */
	public void storePreferences() throws Exception {
		updatePreferences();
		PortletPreferences preferences = getPreferences();
		preferences.store();
	}

	public caf.war.StudentTaskV2.StudentTaskV2 getStudentTaskV2()  {
		if (studentTaskV2 == null) {
		    studentTaskV2 = (caf.war.StudentTaskV2.StudentTaskV2)resolveExpression("#{StudentTaskV2}");
		}
		return studentTaskV2;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getCancelUrl() throws Exception {
		return (String) getPreferenceValue("cancelUrl", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setCancelUrl(String cancelUrl) throws Exception {
		setPreferenceValue("cancelUrl", cancelUrl);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getFinishUrl() throws Exception {
		return (String) getPreferenceValue("finishUrl", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setFinishUrl(String finishUrl) throws Exception {
		setPreferenceValue("finishUrl", finishUrl);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getTaskID() throws Exception {
		return (String) getPreferenceValue("taskID", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setTaskID(String taskID) throws Exception {
		setPreferenceValue("taskID", taskID);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getHeaderTitle() throws Exception {
		return (String) getPreferenceValue("HeaderTitle", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setHeaderTitle(String headerTitle) throws Exception {
		setPreferenceValue("HeaderTitle", headerTitle);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getShowDebug() throws Exception {
		return (Boolean) getPreferenceValue("showDebug", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setShowDebug(Boolean showDebug) throws Exception {
		setPreferenceValue("showDebug", showDebug);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStud_ref_no() throws Exception {
		return (String) getPreferenceValue("stud_ref_no", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStud_ref_no(String stud_ref_no) throws Exception {
		setPreferenceValue("stud_ref_no", stud_ref_no);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStud_crse_year_id() throws Exception {
		return (String) getPreferenceValue("stud_crse_year_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStud_crse_year_id(String stud_crse_year_id) throws Exception {
		setPreferenceValue("stud_crse_year_id", stud_crse_year_id);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getEditMode() throws Exception {
		return (Boolean) getPreferenceValue("editMode", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setEditMode(Boolean editMode) throws Exception {
		setPreferenceValue("editMode", editMode);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getRenderPortlet() throws Exception {
		return (Boolean) getPreferenceValue("renderPortlet", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setRenderPortlet(Boolean renderPortlet) throws Exception {
		setPreferenceValue("renderPortlet", renderPortlet);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getTaskAction() throws Exception {
		return (String) getPreferenceValue("taskAction", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setTaskAction(String taskAction) throws Exception {
		setPreferenceValue("taskAction", taskAction);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getInactiveTime() throws Exception {
		return (String) getPreferenceValue("inactiveTime", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setInactiveTime(String inactiveTime) throws Exception {
		setPreferenceValue("inactiveTime", inactiveTime);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getClearQue() throws Exception {
		return (String) getPreferenceValue("clearQue", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setClearQue(String clearQue) throws Exception {
		setPreferenceValue("clearQue", clearQue);
	}

	public caf.war.StudentTaskV2.studenttaskv2relatedtasksview.StudentTaskV2RelatedTasksViewDefaultviewView getStudentTaskV2RelatedTasksViewDefaultviewView()  {
		if (studentTaskV2RelatedTasksViewDefaultviewView == null) {
		    studentTaskV2RelatedTasksViewDefaultviewView = (caf.war.StudentTaskV2.studenttaskv2relatedtasksview.StudentTaskV2RelatedTasksViewDefaultviewView)resolveExpression("#{StudentTaskV2RelatedTasksViewDefaultviewView}");
		}
	
	    resolveDataBinding(STUDENTTASKV2RELATEDTASKSVIEWDEFAULTVIEWVIEW_PROPERTY_BINDINGS, studentTaskV2RelatedTasksViewDefaultviewView, "studentTaskV2RelatedTasksViewDefaultviewView", false, false);
		return studentTaskV2RelatedTasksViewDefaultviewView;
	}

}