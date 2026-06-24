/**
 * 
 */
package caf.war.StudentTaskV2.studenttaskv2view;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * This class holds the information necessary for the refresh timer to function
 * @author BSU-User
 *
 */
@ManagedBean(name = "Timer")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Timer extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {
	
	private java.lang.String lastRequestTime;
	private java.lang.String inactivityTime;


	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    };
    
	public java.lang.String getLastRequestTime()  {
		
		return lastRequestTime;
	}

	public void setLastRequestTime(java.lang.String lastRequestTime)  {
		this.lastRequestTime = lastRequestTime;
	}

	public java.lang.String getInactivityTime()  {
		
		return inactivityTime;
	}

	public void setInactivityTime(java.lang.String inactivityTime)  {
		this.inactivityTime = inactivityTime;
	};

}