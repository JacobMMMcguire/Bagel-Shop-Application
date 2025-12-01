module BagelShop {
	requires javafx.controls;
	requires javafx.graphics;
	
	//Added this line to make Java recognize the java.fxml.jar which IS in the library but not recognized for some reason
	//https://www.google.com/search?q=The+package+javafx.fxml+is+not+accessible+eclipse+javafx.fxml.jar+in+library&sca_esv=71257c4f8bc4b1e9&sxsrf=AE3TifPu3h5XJktrvxC1nXKw9PvOcWhGqQ%3A1760891663290&ei=DxP1aLTAEeerptQPjoLYgQs&ved=0ahUKEwj0g9DQ2LCQAxXnlYkEHQ4BNrAQ4dUDCBA&uact=5&oq=The+package+javafx.fxml+is+not+accessible+eclipse+javafx.fxml.jar+in+library&gs_lp=Egxnd3Mtd2l6LXNlcnAiTFRoZSBwYWNrYWdlIGphdmFmeC5meG1sIGlzIG5vdCBhY2Nlc3NpYmxlIGVjbGlwc2UgamF2YWZ4LmZ4bWwuamFyIGluIGxpYnJhcnlIxeEBUIIIWOneAXABeACQAQCYAcYBoAHaHqoBBDEuMje4AQPIAQD4AQGYAg2gAsAOwgIKEAAYsAMY1gQYR8ICBBAjGCfCAgUQABjvBcICBBAhGBXCAgUQIRigAcICBxAhGKABGArCAggQABiiBBiJBcICBBAhGAqYAwCIBgGQBgiSBwYxLjExLjGgB_MxsgcGMC4xMS4xuAe5DsIHBjAuMTEuMsgHFw&sclient=gws-wiz-serp
	requires javafx.fxml;
	requires javafx.base;
	
	opens application to javafx.graphics, javafx.fxml;
}
