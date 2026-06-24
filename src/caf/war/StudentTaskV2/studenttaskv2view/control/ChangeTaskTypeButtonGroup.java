package caf.war.StudentTaskV2.studenttaskv2view.control;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.webmethods.caf.faces.annotations.BeanType;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;

/**
 * This bean holds the information for the Change Task Type buttons
 * @author Paddy
 *
 */
@ManagedBean(name = "ChangeTaskTypeButtonGroup")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class ChangeTaskTypeButtonGroup extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private ButtonVisualProperties changeToStudentCorres = null;
	private static final String[][] CHANGETOSTUDENTCORRES_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties changeToDSACorres = null;
	private static final String[][] CHANGETODSACORRES_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties changeToNMSBApp = null;
	private static final String[][] CHANGETONMSBAPP_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties changeToStudApp = null;
	private static final String[][] CHANGETOSTUDAPP_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String buttonGroupColour = "background-color: #C4AFAC";

	/**
     * This method reverts the values of the bean back to default values and propagates the action
     * to any child beans 
     */
    protected void release() {
    	this.getChangeToDSACorres().release();
    	this.getChangeToNMSBApp().release();
    	this.getChangeToStudApp().release();
    	this.getChangeToStudentCorres().release();
    }

	public ButtonVisualProperties getChangeToStudentCorres()  {
		if (changeToStudentCorres == null) {
			changeToStudentCorres = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(CHANGETOSTUDENTCORRES_PROPERTY_BINDINGS, changeToStudentCorres, "changeToStudentCorres", false, false);
		return changeToStudentCorres;
	}

	public void setChangeToStudentCorres(ButtonVisualProperties changeToStudentCorres)  {
		this.changeToStudentCorres = changeToStudentCorres;
	}

	public ButtonVisualProperties getChangeToDSACorres()  {
		if (changeToDSACorres == null) {
			changeToDSACorres = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(CHANGETODSACORRES_PROPERTY_BINDINGS, changeToDSACorres, "changeToDSACorres", false, false);
		return changeToDSACorres;
	}

	public void setChangeToDSACorres(ButtonVisualProperties changeToDSACorres)  {
		this.changeToDSACorres = changeToDSACorres;
	}

	public ButtonVisualProperties getChangeToNMSBApp()  {
		if (changeToNMSBApp == null) {
			changeToNMSBApp = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(CHANGETONMSBAPP_PROPERTY_BINDINGS, changeToNMSBApp, "changeToNMSBApp", false, false);
		return changeToNMSBApp;
	}

	public void setChangeToNMSBApp(ButtonVisualProperties changeToNMSBApp)  {
		this.changeToNMSBApp = changeToNMSBApp;
	}

	public ButtonVisualProperties getChangeToStudApp()  {
		if (changeToStudApp == null) {
			changeToStudApp = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(CHANGETOSTUDAPP_PROPERTY_BINDINGS, changeToStudApp, "changeToStudApp", false, false);
		return changeToStudApp;
	}

	public void setChangeToStudApp(ButtonVisualProperties changeToStudApp)  {
		this.changeToStudApp = changeToStudApp;
	}

	public java.lang.String getButtonGroupColour()  {
		
		return buttonGroupColour;
	}

	public void setButtonGroupColour(java.lang.String buttonGroupColour)  {
		this.buttonGroupColour = buttonGroupColour;
	};
}