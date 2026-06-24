package caf.war.StudentTaskV2.studenttaskv2view;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * This bean is responsible for holding information relating to pending a task
 * @author BSU-User
 *
 */
@ManagedBean(name = "PendRequest")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class PendRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {
	
	private java.lang.String pendStatus;
	private java.lang.String dueDate;


	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setPendStatus("");
    	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	    Calendar cal  = new GregorianCalendar();
	    cal.add(Calendar.DATE, 1);
	    Date tomorrow = cal.getTime();
	    String tomorrowFormatted = sdf.format(tomorrow);
	    this.setDueDate(tomorrowFormatted);

    
    };
    
	public java.lang.String getPendStatus()  {
		
		return pendStatus;
	}

	public void setPendStatus(java.lang.String pendStatus)  {
		this.pendStatus = pendStatus;
	}

	public java.lang.String getDueDate()  {
		
		return dueDate;
	}

	public void setDueDate(java.lang.String dueDate)  {
		this.dueDate = dueDate;
	};

}