import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { UserServiceService } from '../../user-service.service';

@Component({
  selector: 'app-trans-update',
  templateUrl: './trans-update.component.html',
  styleUrls: ['./trans-update.component.css']
})
export class TransUpdateComponent implements OnInit {

  public tid:any=""
  public trans:any=undefined;
 public msg: String="";

  constructor(private http:HttpClient,private userSer:UserServiceService, private actrout:ActivatedRoute, private router:Router){
    this.tid=actrout.snapshot.paramMap.get("id");
  }

  ngOnInit(): void {
    const token=this.userSer.getUserInfo().token;
    const headers=new HttpHeaders({'Authorization':"Bearer "+token});
    this.http.get("http://localhost:8080/auth/cust/gettrans/"+this.tid,{headers:headers}).subscribe((result:any)=>{
      if(result.status){
        this.trans=result.data;
      }
    })
  }

  public updtrans(){
    const token=this.userSer.getUserInfo().token;
    const headers=new HttpHeaders({'Content-Type':'application/json','Authorization':"Bearer "+token});
    this.http.put("http://localhost:8080/auth/cust/updtrans/"+this.tid,this.trans,{headers}).subscribe((result:any)=>{
      if(result.status){
        this.router.navigateByUrl('/customer/trans');
      }
         this.msg=result.msg;
    })
  }
}
