package util;

public class RecommendationEngine {

public static String getResult(String crop,double n,double p,double k,double ph,double land){

String result="";
double scale=Math.max(1,land/2);

/* RICE */
if(crop.equalsIgnoreCase("rice")){
if(n<60) result+="Urea: "+(12*scale)+" kg\n";
if(p<40) result+="DAP: "+(10*scale)+" kg\n";
if(k<40) result+="MOP: "+(8*scale)+" kg\n";
}

/* WHEAT */
else if(crop.equalsIgnoreCase("wheat")){
if(n<50) result+="Urea: "+(10*scale)+" kg\n";
if(p<30) result+="DAP: "+(8*scale)+" kg\n";
if(k<30) result+="MOP: "+(6*scale)+" kg\n";
}

/* MAIZE */
else if(crop.equalsIgnoreCase("maize")){
if(n<70) result+="Urea: "+(14*scale)+" kg\n";
if(p<50) result+="DAP: "+(12*scale)+" kg\n";
}

/* SUGARCANE */
else if(crop.equalsIgnoreCase("sugarcane")){
if(n<80) result+="Urea: "+(16*scale)+" kg\n";
if(k<60) result+="MOP: "+(14*scale)+" kg\n";
}

/* BAJRA */
else if(crop.equalsIgnoreCase("bajra")){
if(n<40) result+="Urea: "+(8*scale)+" kg\n";
if(p<20) result+="DAP: "+(6*scale)+" kg\n";
}

/* PH FIX */
if(ph<6) result+="Lime: "+(5*scale)+" kg\n";
else if(ph>7.5) result+="Gypsum: "+(5*scale)+" kg\n";

if(result.equals("")) result="Soil is Healthy 🌿";

return result;
}
}