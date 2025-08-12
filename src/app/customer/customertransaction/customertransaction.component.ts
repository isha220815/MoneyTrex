import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { NgForm } from '@angular/forms';
import { UserServiceService } from 'src/app/user-service.service';

@Component({
  selector: 'app-customertransaction',
  templateUrl: './customertransaction.component.html',
  styleUrls: ['./customertransaction.component.css']
})
export class CustomertransactionComponent implements OnInit{
  public msg:String="";
  public translist:any[]=[]
  constructor(private http:HttpClient,private userSer:UserServiceService){}
  ngOnInit(): void {
    const token=this.userSer.getUserInfo().token;
    const headers=new HttpHeaders({'Authorization':"Bearer "+token});
      this.http.get("http://localhost:8080/auth/cust/translist",{headers}).subscribe((result:any)=>{
      this.translist=result.data;
      })
  }
public makeTrans(myform:any){
    const token=this.userSer.getUserInfo().token;
    const headers=new HttpHeaders({'Content-Type':"application/json",'Authorization':"Bearer "+token});
    this.http.post("http://localhost:8080/auth/cust/savetrans",myform.value,{headers}).subscribe((result:any)=>{
      if(result.status)
       this.translist.push(result.data);
      this.msg=result.msg;
    })
}

public del(tid:any){
  const token=this.userSer.getUserInfo().token;
//  console.log("Token is :" ,token)
  const headers=new HttpHeaders({'Authorization':"Bearer "+token});
  this.http.delete("http://localhost:8080/auth/cust/deltrans/"+tid,{headers}).subscribe((result:any)=>{
    if(result.status){
      let i=this.translist.findIndex((tr:any)=>tr.transactionid==tid);
      this.translist.splice(i,1);
    }
  })
}

}