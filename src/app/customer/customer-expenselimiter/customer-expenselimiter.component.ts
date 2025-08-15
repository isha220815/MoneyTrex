import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { UserServiceService } from 'src/app/user-service.service';

@Component({
  selector: 'app-customer-expenselimiter',
  templateUrl: './customer-expenselimiter.component.html',
  styleUrls: ['./customer-expenselimiter.component.css']
})
export class CustomerExpenselimiterComponent implements OnInit{

public limit: any=null;

constructor(private http:HttpClient, private userSer:UserServiceService){

}

ngOnInit(): void {
   const token =this.userSer.getUserInfo().token;
   console.log("hello : ",token)
  const headers=new HttpHeaders({'Authorization': "Bearer " + token});
  this.http.get("http://localhost:8080/auth/cust/getlimit",{headers}).subscribe((result:any)=>{
    if(result.status){
      
      this.limit=result.data;
    }
    
  })
}

  public setLimit(myform:any){
    console.log("Form Value: ", myform.value);
    const token =this.userSer.getUserInfo().token;
    const headers=new HttpHeaders({'Content-Type':'application/json','Authorization': "Bearer " + token});
    this.http.post("http://localhost:8080/auth/cust/savelimit", myform.value, { headers }).subscribe((result:any)=>{
      if(result.status){
        this.limit=result.data;
      }
      else{
        alert("Error: " + result.message);
      }
    })
  }

  public del(){
    const token=this.userSer.getUserInfo().token;
    const headers=new HttpHeaders({'Authorization':"Bearer "+token});
    this.http.delete("http://localhost:8080/auth/cust/dellimit/"+this.limit.limiterid,{headers}).subscribe((result:any)=>
    {
      if(result.status){
        this.limit=null;
      }
    })
}
}
