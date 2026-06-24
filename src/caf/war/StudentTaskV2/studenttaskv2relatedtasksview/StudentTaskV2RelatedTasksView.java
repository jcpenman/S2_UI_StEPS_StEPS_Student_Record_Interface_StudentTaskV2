/**
 * 
 */
package caf.war.StudentTaskV2.studenttaskv2relatedtasksview;

/**
 * @author z617706
 *
 */

import javax.portlet.PortletPreferences;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "StudentTaskV2RelatedTasksView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentTaskV2RelatedTasksView", beanType = BeanType.PORTLET)
public class StudentTaskV2RelatedTasksView  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private transient caf.war.StudentTaskV2.StudentTaskV2 studentTaskV2 = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"current_stud_ref", "current_session", "main_task_id", "stud_crse_year_ref"
	};
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public StudentTaskV2RelatedTasksView() {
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
	public String getCurrent_stud_ref() throws Exception {
		return (String) getPreferenceValue("current_stud_ref", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setCurrent_stud_ref(String current_stud_ref) throws Exception {
		setPreferenceValue("current_stud_ref", current_stud_ref);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getCurrent_session() throws Exception {
		return (String) getPreferenceValue("current_session", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setCurrent_session(String current_session) throws Exception {
		setPreferenceValue("current_session", current_session);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getMain_task_id() throws Exception {
		return (String) getPreferenceValue("main_task_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setMain_task_id(String main_task_id) throws Exception {
		setPreferenceValue("main_task_id", main_task_id);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStud_crse_year_ref() throws Exception {
		return (String) getPreferenceValue("stud_crse_year_ref", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStud_crse_year_ref(String stud_crse_year_ref) throws Exception {
		setPreferenceValue("stud_crse_year_ref", stud_crse_year_ref);
	}

	
}