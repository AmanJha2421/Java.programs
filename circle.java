package com.cwh.shape;
public class circle extends shape{
    circle(int dim1, int dim2){
        super(dim1,-1);
    } 
    public double area(){
        return Math.PI*this.dim1*this.dim1;
    }
    public double volume(){
        return(4/3)*Math.PI*this.dim1*this.dim1*this.dim1;
    }
    
}
