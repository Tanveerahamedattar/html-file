Text properties

1.font weight:bold ,500-900 <p>300-400;



2.text-decoration:underline blue wavy, overline blue,	line-through blue;



3.font style:italic 

&#x20;  font-family:

&#x20;  font-size:16-32

&#x20;  color

4\.  ~~Prit.html~~ text-decoration:none; Prit.html



5.text-align:center,left,right,justify



6.line-height : 1.5



7.letter pacing:10px







Selectors



grouping selector 



h1,h2,p

{

color:red;

}



class selector

.div

{

color:red;

}



id selector

.div

{

color:red;

}



combinator selector

.div p #targets <p>tag of this specific div element

{

color:red;

}



UNIVERSAL SELECTOR

\#applies to every tag of html file

\*{

color:red;

}



Pseduo elements

makes first letter of para Bigger



p::first-letter

{

text-transform:uppercase;

font-size:20px;

font-weight:700;

}





\#select content, color of text changes

p::selection
{
color:red;
}

Border Box

box-sizing:content-box;  
(height:100px+width:200px+padding:20px)=400px

~~here padding gets added and  content in it is fixed so box gets big

box-sizing:border-box; 
~~~its preferred
(height:100px+width:200px+padding:20px)=300px

*here padding gets added and  content gets compressed so box gets same size.


*{	#used for universal selector
box-sizing:border-box; 
}

MARGIN PROPERTIES

margin-top:10px;
margin-bottom:10px;
margin-left:10px;
margin-right:10px;

margin:10px 10px 20px 20px;


AUTO VALUE

to make any container to be center irrespective pf dimensions use 
height:auto;
width:auto;
it will  be  center if you minimize maximize the screen

MAX-WIDTH

it is a css property for responsive design 

div{
max-width:500px;
}
#now this will shrink if size<500px; if >500px appears same as size.

span{
max-width:500px;		#this doesnt work for inline element so add 
width:100%;		(#extra )
}

MAX-HEIGHT
MIN-HEIGHT

OVERFLOW PROPERTIES

hidden 
scroll
auto

MEASUREMENTS 

1.PERCENTAGES 

~these are used to child so if parent changes size child also changes size use %
width:50%;

~widely used for max-width:50%;
APPLICATIONS
main container;
images;
border:radius;



2.rem

IN MEDIA QUERIES

!commonly used for font size,margins,paddings to create fully responsive designs

~1rem=16px
 

APPLICATIONS
font:size:1rem;
padding:0.5rem;
margin:0.5;

direct applies to root HTML{} element and elements like a,p,h1 etc ...


Global Scaling with Root Font Size: Since 1rem equals the font size of the <html> element (typically 16px by default), updating the root font size within media queries allows you to scale the entire UI proportionally. For example, lowering the root font size on smaller devices shrinks text, margins, and padding simultaneously, ensuring a better fit without editing every element.

3.em

~actually these are used to target elements unlike rems 

a{
padding :0.4em 0.4em;
}

4.pixels

APPLICATIONS
border:radius:2px;
border :1px solid black;
letter spacing : 2px;
shadow:2px;
max-width:200px;





FOR SCALING THE ELEMENTS ON BROWSER RATHER THAN USING px FOCUS ON rem AND em to make it more responsive


	FLEXBOX
flex-direction:row;
flex-direction:row-reverse;
flex-direction:column;
flex-direction:column-reverse;

text-align:center #wont work for flexbox container    unlike div

ROWS L-R to R-L

justify-content:flex-start;
justify-content:flex-end;
justify-content:flex-center;
justify-content:space-between;
justify-content:space-around;/space-evenly;

COLUMNS TOP-BOTTOM

align-items:stretch;
align-items:flex-start;
align-items:flex-end;
align-items:center;
align-items:baseline;

WHEN HEIGHT IS NOT ASSIGNED TO A D IV

flex-direction:column
THIS WILL ACT HORIZONTALLY
align-items:stretch;
align-items:flex-start;
align-items:flex-end;
align-items:center;
align-items:baseline;


GRID

2 Dimensional Layout 
~Rows and ~Columns

grid-template-columns (width):1fr 1fr 1fr 1fr;		(4 columns)
grid-template-rows (height):1fr 1fr 1fr 1fr	;		repeat(4 1fr)

4 rows and 4 Columns

row-gap:10px;
column-gap:10px;
SHORTHAND IS 

gap:40px;

GRID LAYOUT PROPERTIES

justify-content : start;
justify-content : end;
justify-content : center;
justify-content : stretch;
justify-content : space-between;
justify-content : space-around;
justify-content : space-evenly;


align-content : center;
align-content : start;
align-content :end;
align-content :space-between;
align-content : space-around;
align-content :space-evenly;





on grid child 
justify-self : start, center, end;
align-self : start center,end;



MEDIA QUERIES

/* DESKTOPS*/

@media (max-width:  87.5em) 		1440px/16
{
html{
font-size:62.5%----------> 10px will affect to all rem values
}

}

/*LANDSCAPE TABLETS */

@media (max-width:  64em) 		1024/16
{
html{
font-size:50%----------> 8px will affect to all rem values
}

/*POTRAIT TABLETS */


@media (max-width:  48em)	600px/16=37.5em	

{
html{
font-size:45%----------> 10px will affect to all rem values
}
}

/*PHONES*/

@media (max-width:  30em)	600px/16=37.5em	

{
html{
font-size:45%----------> 10px will affect to all rem values
}
}





@media (min-width: 1024px) {
  html { 
    font-size: 20px; 
  }

  /* Targets only <a> tags inside an element with class "menu" */
  .menu a {
    padding: 2rem 4rem;
    font-size: 1.5rem;
  }
}